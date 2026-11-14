package io.github.michdo93.openhab;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Base64;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

/**
 * Core HTTP client for the openHAB REST API – the counterpart of {@code OpenHABClient}
 * in python-openhab-rest-client.
 *
 * <p>Without external dependencies (only {@code java.net.http}). The REST classes
 * ({@link Items}, {@link Things}, {@link Rules}, …) take an instance in their constructor.
 *
 * <pre>{@code
 * // API token (recommended)
 * OpenHABClient client = new OpenHABClient("http://127.0.0.1:8080", null, null, "oh.mytoken.xxx");
 *
 * // Basic Authentication (has to be enabled in openHAB, also used by myopenHAB)
 * OpenHABClient client = new OpenHABClient("http://127.0.0.1:8080", "user", "password");
 * }</pre>
 *
 * <p>The low-level methods {@link #get}, {@link #post}, {@link #put}, {@link #delete} return the
 * decoded JSON ({@code Map}, {@code List}, …), the response text, or a {@link StatusResponse}
 * for empty bodies. They throw {@link OpenHABHTTPError} for 4xx/5xx and
 * {@link OpenHABRequestException} if no answer arrives. The REST classes translate both into
 * {@code {"error": "..."}}, just like the Python library.
 */
public class OpenHABClient implements AutoCloseable {

    /** Default timeout in seconds for normal requests. */
    public static final double DEFAULT_TIMEOUT = 10;
    /** Timeout in seconds for connecting an event stream (there is no read timeout). */
    public static final double SSE_CONNECT_TIMEOUT = 10;

    public final String url;
    public final String username;
    public final String password;
    public final String token;
    public final double timeout;
    public boolean isCloud = false;
    public boolean isLoggedIn = false;

    private final HttpClient http;

    /**
     * Creates a client and checks whether openHAB is reachable ({@link #isLoggedIn}).
     *
     * @param url      base URL of the openHAB server, e.g. {@code "http://127.0.0.1:8080"}
     * @param username optional; user name for Basic Authentication
     * @param password optional; password for Basic Authentication
     * @param token    optional; API token (Bearer), takes precedence over Basic Authentication
     * @param timeout  timeout in seconds for normal requests (event streams: only for connecting)
     */
    public OpenHABClient(String url, String username, String password, String token, double timeout) {
        this.url = url.replaceAll("/+$", "");
        this.username = username;
        this.password = password;
        this.token = token;
        this.timeout = timeout;
        this.http = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_1_1)
                .connectTimeout(Duration.ofMillis((long) (Math.max(timeout, SSE_CONNECT_TIMEOUT) * 1000)))
                .followRedirects(HttpClient.Redirect.NORMAL)
                .build();
        login();
    }

    public OpenHABClient(String url, String username, String password, String token) {
        this(url, username, password, token, DEFAULT_TIMEOUT);
    }

    public OpenHABClient(String url, String username, String password) {
        this(url, username, password, null, DEFAULT_TIMEOUT);
    }

    public OpenHABClient(String url) {
        this(url, null, null, null, DEFAULT_TIMEOUT);
    }

    // ── Connection check ───────────────────────────────────────────────────────

    private void login() {
        isCloud = url.equals("https://myopenhab.org") || url.equals("https://home.myopenhab.org");
        try {
            HttpRequest.Builder b = HttpRequest.newBuilder(URI.create(url + "/rest/")).GET()
                    .timeout(Duration.ofMillis((long) (timeout * 1000)));
            authorize(b);
            HttpResponse<Void> r = http.send(b.build(), HttpResponse.BodyHandlers.discarding());
            isLoggedIn = r.statusCode() < 400;
            if (!isLoggedIn) {
                System.err.println("HTTP error occurred: " + r.statusCode() + " "
                        + kind(r.statusCode()) + ": " + reason(r.statusCode()) + " for url: " + url + "/rest/");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            System.err.println("Connection error occurred: " + describe(e));
        }
    }

    private void authorize(HttpRequest.Builder b) {
        if (token != null && !token.isEmpty()) {
            b.header("Authorization", "Bearer " + token);
        } else if (username != null && !username.isEmpty() && password != null && !password.isEmpty()) {
            String creds = Base64.getEncoder()
                    .encodeToString((username + ":" + password).getBytes(StandardCharsets.UTF_8));
            b.header("Authorization", "Basic " + creds);
        }
    }

    // ── URLs ───────────────────────────────────────────────────────────────────

    /** Builds the absolute URL for a resource path (with or without the /rest prefix). */
    String buildUrl(String resourcePath, Map<String, ?> params) {
        String path = resourcePath.trim();
        if (!path.startsWith("http://") && !path.startsWith("https://")) {
            if (!path.startsWith("/")) {
                path = "/" + path;
            }
            if (!(path.equals("/rest") || path.startsWith("/rest/") || path.startsWith("/rest?"))) {
                path = "/rest" + path;
            }
            path = url + path;
        }
        int q = path.indexOf('?');
        String base = q >= 0 ? path.substring(0, q) : path;
        String query = q >= 0 ? path.substring(q + 1) : "";
        // "#" is valid inside openHAB UIDs (channel and action UIDs) but would start a fragment.
        base = encodePath(base.replace("#", "%23"));
        String extra = urlencode(cleanParams(params));
        if (!extra.isEmpty()) {
            query = query.isEmpty() ? extra : query + "&" + extra;
        }
        return query.isEmpty() ? base : base + "?" + query;
    }

    /** Percent-encodes characters that are not allowed in a URL path (spaces, umlauts, …). */
    static String encodePath(String s) {
        StringBuilder sb = new StringBuilder();
        for (byte b : s.getBytes(StandardCharsets.UTF_8)) {
            int c = b & 0xff;
            if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9')
                    || "-._~:/?@!$&'()*+,;=%".indexOf(c) >= 0) {
                sb.append((char) c);
            } else {
                sb.append('%').append(String.format("%02X", c));
            }
        }
        return sb.toString();
    }

    /** Removes {@code null} values and converts booleans to "true"/"false", lists to "a,b". */
    static Map<String, String> cleanParams(Map<String, ?> params) {
        Map<String, String> clean = new LinkedHashMap<>();
        if (params == null) {
            return clean;
        }
        for (Map.Entry<String, ?> e : params.entrySet()) {
            Object v = e.getValue();
            if (v == null) {
                continue;
            }
            if (v instanceof Collection) {
                StringJoiner j = new StringJoiner(",");
                for (Object o : (Collection<?>) v) {
                    j.add(String.valueOf(o));
                }
                clean.put(e.getKey(), j.toString());
            } else {
                clean.put(e.getKey(), String.valueOf(v));
            }
        }
        return clean;
    }

    static String urlencode(Map<String, ?> params) {
        StringJoiner j = new StringJoiner("&");
        if (params != null) {
            for (Map.Entry<String, ?> e : params.entrySet()) {
                j.add(URLEncoder.encode(e.getKey(), StandardCharsets.UTF_8) + "="
                        + URLEncoder.encode(String.valueOf(e.getValue()), StandardCharsets.UTF_8));
            }
        }
        return j.toString();
    }

    // ── Errors ─────────────────────────────────────────────────────────────────

    private static String kind(int status) {
        return status < 500 ? "Client Error" : "Server Error";
    }

    static String describe(Throwable e) {
        String m = e.getMessage();
        String n = e.getClass().getSimpleName();
        if (e instanceof java.net.http.HttpTimeoutException) {
            return "Timeout: " + (m != null ? m : "request timed out");
        }
        if (e instanceof java.net.ConnectException) {
            return m != null && !m.isEmpty() ? "Connection refused: " + m : "Connection refused";
        }
        return m != null && !m.isEmpty() ? m : n;
    }

    /** Like requests' raise_for_status(), with the error message openHAB sends in the body. */
    private static void raiseForStatus(int status, String requestUrl, String body) {
        if (status < 400) {
            return;
        }
        String message = "";
        String text = body == null ? "" : body.trim();
        try {
            Object parsed = Json.parse(text);
            // some endpoints (e.g. the sitemap event stream) send the error object as a JSON string
            if (parsed instanceof String && ((String) parsed).trim().startsWith("{")) {
                parsed = Json.parse((String) parsed);
            }
            if (parsed instanceof Map) {
                Object error = ((Map<?, ?>) parsed).get("error");
                if (error instanceof Map) {
                    Object m = ((Map<?, ?>) error).get("message");
                    message = m == null ? "" : String.valueOf(m);
                } else {
                    message = error == null ? "" : String.valueOf(error);
                }
            }
        } catch (IllegalArgumentException e) {
            message = text.length() > 200 ? text.substring(0, 200) : text;
        }
        String msg = status + " " + kind(status) + ": " + reason(status) + " for url: " + requestUrl;
        if (!message.isEmpty()) {
            msg += " (" + message + ")";
        }
        throw new OpenHABHTTPError(msg, status, message);
    }

    // ── Requests ───────────────────────────────────────────────────────────────

    private Object executeRequest(String method, String resourcePath, Map<String, ?> headers,
                                  Object data, Map<String, ?> params) {
        if (resourcePath == null || resourcePath.isEmpty() || method == null) {
            throw new IllegalArgumentException("You must specify a valid resource path and HTTP method!");
        }
        String requestUrl = buildUrl(resourcePath, params);
        Map<String, String> h = new LinkedHashMap<>();
        String contentTypeKey = null;
        if (headers != null) {
            for (Map.Entry<String, ?> e : headers.entrySet()) {
                if (e.getValue() != null) {
                    h.put(e.getKey(), String.valueOf(e.getValue()));
                    if (e.getKey().equalsIgnoreCase("content-type")) {
                        contentTypeKey = e.getKey();
                    }
                }
            }
        }
        String body = null;
        if (data != null) {
            if (data instanceof String) {
                body = (String) data;
                if (!body.isEmpty() && contentTypeKey == null) {
                    // openHAB rejects bodies without a matching media type (415)
                    String t = body.stripLeading();
                    boolean isJson = t.startsWith("{") || t.startsWith("[");
                    h.put("Content-Type", isJson ? "application/json" : "text/plain");
                }
            } else if (data instanceof Map && contentTypeKey != null
                    && h.get(contentTypeKey).toLowerCase().contains("x-www-form-urlencoded")) {
                @SuppressWarnings("unchecked")
                Map<String, ?> form = (Map<String, ?>) data;
                body = urlencode(cleanParams(form));
            } else if (data instanceof Number || data instanceof Boolean) {
                body = String.valueOf(data);
                if (contentTypeKey == null) {
                    h.put("Content-Type", "text/plain");
                }
            } else {
                body = Json.stringify(data);
                if (contentTypeKey == null) {
                    h.put("Content-Type", "application/json");
                }
            }
        }
        HttpRequest.Builder b;
        try {
            b = HttpRequest.newBuilder(URI.create(requestUrl))
                    .timeout(Duration.ofMillis((long) (timeout * 1000)));
        } catch (IllegalArgumentException e) {
            throw new OpenHABRequestException("Invalid URL " + requestUrl + ": " + e.getMessage(), e);
        }
        authorize(b);
        for (Map.Entry<String, String> e : h.entrySet()) {
            b.setHeader(e.getKey(), e.getValue());
        }
        HttpRequest.BodyPublisher pub = body == null ? HttpRequest.BodyPublishers.noBody()
                : HttpRequest.BodyPublishers.ofString(body, StandardCharsets.UTF_8);
        b.method(method, pub);
        HttpResponse<byte[]> r;
        try {
            r = http.send(b.build(), HttpResponse.BodyHandlers.ofByteArray());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new OpenHABRequestException("Interrupted: " + requestUrl, e);
        } catch (IOException e) {
            throw new OpenHABRequestException(describe(e) + " (" + requestUrl + ")", e);
        }
        // openHAB sends UTF-8 (e.g. "21.5 °C") without always declaring it
        String text = new String(r.body(), StandardCharsets.UTF_8);
        raiseForStatus(r.statusCode(), requestUrl, text);
        if (text.trim().isEmpty()) {
            StatusResponse s = new StatusResponse(r.statusCode());
            r.headers().firstValue("Location").ifPresent(loc -> s.put("location", loc));
            return s;
        }
        String ct = r.headers().firstValue("Content-Type").orElse("");
        if (ct.contains("json")) {
            try {
                return Json.parse(text);
            } catch (IllegalArgumentException e) {
                return text;
            }
        }
        return text;
    }

    /** GET request. @return decoded JSON, text, or a {@link StatusResponse} for empty bodies. */
    public Object get(String endpoint, Map<String, ?> headers, Map<String, ?> params) {
        return executeRequest("GET", endpoint, headers, null, params);
    }

    public Object get(String endpoint) {
        return get(endpoint, null, null);
    }

    /** POST request; {@code data} may be a String, a Map/List (sent as JSON) or a number. */
    public Object post(String endpoint, Map<String, ?> headers, Object data, Map<String, ?> params) {
        return executeRequest("POST", endpoint, headers, data, params);
    }

    public Object post(String endpoint, Object data) {
        return post(endpoint, null, data, null);
    }

    /** PUT request; {@code data} may be a String, a Map/List (sent as JSON) or a number. */
    public Object put(String endpoint, Map<String, ?> headers, Object data, Map<String, ?> params) {
        return executeRequest("PUT", endpoint, headers, data, params);
    }

    public Object put(String endpoint, Object data) {
        return put(endpoint, null, data, null);
    }

    /** DELETE request. */
    public Object delete(String endpoint, Map<String, ?> headers, Object data, Map<String, ?> params) {
        return executeRequest("DELETE", endpoint, headers, data, params);
    }

    public Object delete(String endpoint) {
        return delete(endpoint, null, null, null);
    }

    // ── Server-Sent Events ─────────────────────────────────────────────────────

    /**
     * Opens a Server-Sent Events stream. There is no read timeout, because an event stream may
     * stay silent for a long time (openHAB sends an ALIVE message every few seconds).
     *
     * @param url     absolute URL or resource path, e.g. {@code "/rest/events"}
     * @param headers optional; additional headers
     * @param params  optional; query parameters
     * @throws OpenHABHTTPError        if the server rejects the request
     * @throws OpenHABRequestException if the server is not reachable
     */
    public SSEConnection executeSSE(String url, Map<String, ?> headers, Map<String, ?> params) {
        String requestUrl = buildUrl(url, params);
        HttpRequest.Builder b = HttpRequest.newBuilder(URI.create(requestUrl)).GET();
        authorize(b);
        // identity: a compressed stream would be flushed late, events would arrive delayed
        b.setHeader("Accept", "text/event-stream");
        b.setHeader("Accept-Encoding", "identity");
        b.setHeader("Cache-Control", "no-cache");
        if (headers != null) {
            for (Map.Entry<String, ?> e : headers.entrySet()) {
                if (e.getValue() != null) {
                    b.setHeader(e.getKey(), String.valueOf(e.getValue()));
                }
            }
        }
        HttpResponse<InputStream> r;
        try {
            r = http.send(b.build(), HttpResponse.BodyHandlers.ofInputStream());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new OpenHABRequestException("Interrupted: " + requestUrl, e);
        } catch (IOException e) {
            throw new OpenHABRequestException(describe(e) + " (" + requestUrl + ")", e);
        }
        if (r.statusCode() >= 400) {
            String text;
            try (InputStream in = r.body()) {
                text = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            } catch (IOException e) {
                text = "";
            }
            raiseForStatus(r.statusCode(), requestUrl, text);
        }
        return new SSEConnection(r.body(), requestUrl);
    }

    public SSEConnection executeSSE(String url) {
        return executeSSE(url, null, null);
    }

    /** For symmetry with the Python library; the JDK client keeps no session to close. */
    @Override
    public void close() {
    }

    // ── Reason phrases (Java's HttpClient does not expose them) ────────────────

    private static final Map<Integer, String> REASONS = Map.ofEntries(
            Map.entry(400, "Bad Request"), Map.entry(401, "Unauthorized"), Map.entry(403, "Forbidden"),
            Map.entry(404, "Not Found"), Map.entry(405, "Method Not Allowed"),
            Map.entry(406, "Not Acceptable"), Map.entry(408, "Request Timeout"),
            Map.entry(409, "Conflict"), Map.entry(410, "Gone"), Map.entry(412, "Precondition Failed"),
            Map.entry(413, "Payload Too Large"), Map.entry(415, "Unsupported Media Type"),
            Map.entry(422, "Unprocessable Entity"), Map.entry(429, "Too Many Requests"),
            Map.entry(500, "Internal Server Error"), Map.entry(501, "Not Implemented"),
            Map.entry(502, "Bad Gateway"), Map.entry(503, "Service Unavailable"),
            Map.entry(504, "Gateway Timeout"));

    static String reason(int status) {
        return REASONS.getOrDefault(status, "");
    }

    /** Unmodifiable list helper used by generated code. */
    static List<Object> listOf(Object... values) {
        return java.util.Arrays.asList(values);
    }
}
