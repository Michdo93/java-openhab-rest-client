package io.github.michdo93.openhab;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * Core HTTP client for the openHAB REST API.
 *
 * <p>Zero external dependencies — uses only {@code java.net.HttpURLConnection}.
 * All request methods return either:
 * <ul>
 *   <li>A raw JSON {@link String} for JSON responses</li>
 *   <li>A plain-text {@link String} for text responses</li>
 *   <li>A {@link Map}&lt;String,String&gt; with {@code {"status":"NNN"}} for empty responses</li>
 * </ul>
 *
 * <p>Parse the returned JSON with any library you prefer (Jackson, Gson, org.json, etc.),
 * or use the bundled {@link JsonHelper} for simple key lookups.
 *
 * <pre>{@code
 * // Basic Auth
 * OpenHABClient client = new OpenHABClient("http://127.0.0.1:8080", "openhab", "habopen");
 *
 * // Token Auth
 * OpenHABClient client = new OpenHABClient("http://127.0.0.1:8080", null, null, "oh.openhab.xxx");
 * }</pre>
 */
public class OpenHABClient {

    private final String  baseUrl;
    private final String  username;
    private final String  password;
    private final String  token;

    private boolean isCloud    = false;
    private boolean isLoggedIn = false;

    // ── Constructors ──────────────────────────────────────────────────────────

    public OpenHABClient(String url, String username, String password, String token) {
        this.baseUrl  = url.replaceAll("/+$", "");
        this.username = username;
        this.password = password;
        this.token    = token;
        login();
    }

    public OpenHABClient(String url, String username, String password) {
        this(url, username, password, null);
    }

    public OpenHABClient(String url, String token) {
        this(url, null, null, token);
    }

    // ── Getters ───────────────────────────────────────────────────────────────

    public String  getBaseUrl()    { return baseUrl; }
    public String  getUsername()   { return username; }
    public boolean isCloud()       { return isCloud; }
    public boolean isLoggedIn()    { return isLoggedIn; }

    // ── Login ─────────────────────────────────────────────────────────────────

    public void login() {
        isCloud = baseUrl.contains("myopenhab.org");
        if (isCloud) {
            isLoggedIn = true;
            return;
        }
        try {
            HttpURLConnection conn = openConnection("GET", "/rest", null, null);
            int code = conn.getResponseCode();
            isLoggedIn = (code >= 200 && code < 300);
            conn.disconnect();
        } catch (Exception e) {
            System.err.println("openHAB login error: " + e.getMessage());
        }
    }

    // ── Internal HTTP engine ──────────────────────────────────────────────────

    private HttpURLConnection openConnection(String method, String resourcePath,
                                              Map<String, String> headers,
                                              Map<String, String> params) throws Exception {
        if (!resourcePath.startsWith("/"))     resourcePath = "/" + resourcePath;
        if (!resourcePath.startsWith("/rest")) resourcePath = "/rest" + resourcePath;

        StringBuilder urlStr = new StringBuilder(baseUrl).append(resourcePath);
        if (params != null && !params.isEmpty()) {
            urlStr.append("?");
            boolean first = true;
            for (Map.Entry<String, String> e : params.entrySet()) {
                if (e.getValue() == null) continue;
                if (!first) urlStr.append("&");
                urlStr.append(URLEncoder.encode(e.getKey(),   StandardCharsets.UTF_8.name()));
                urlStr.append("=");
                urlStr.append(URLEncoder.encode(e.getValue(), StandardCharsets.UTF_8.name()));
                first = false;
            }
        }

        URL url = new URL(urlStr.toString());
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod(method);
        conn.setConnectTimeout(8_000);
        conn.setReadTimeout(8_000);

        if (token != null && !token.isEmpty()) {
            conn.setRequestProperty("Authorization", "Bearer " + token);
            conn.setRequestProperty("Content-Type", "application/json");
        } else if (username != null && password != null) {
            String creds = Base64.getEncoder()
                .encodeToString((username + ":" + password).getBytes(StandardCharsets.UTF_8));
            conn.setRequestProperty("Authorization", "Basic " + creds);
        }

        if (headers != null) {
            for (Map.Entry<String, String> h : headers.entrySet()) {
                if (h.getValue() != null) conn.setRequestProperty(h.getKey(), h.getValue());
            }
        }

        return conn;
    }

    /**
     * Executes an HTTP request.
     *
     * @return Raw JSON {@link String}, plain-text {@link String}, or a
     *         status {@link Map}&lt;String,String&gt; for empty bodies.
     */
    Object executeRequest(String method, String resourcePath,
                          Map<String, String> headers,
                          String body,
                          Map<String, String> params) throws OpenHABException {
        try {
            HttpURLConnection conn = openConnection(method, resourcePath, headers, params);

            if (body != null) {
                conn.setDoOutput(true);
                try (OutputStream os = conn.getOutputStream()) {
                    os.write(body.getBytes(StandardCharsets.UTF_8));
                }
            }

            int code = conn.getResponseCode();

            String location = conn.getHeaderField("Location");
            if (location != null) {
                conn.disconnect();
                Map<String, String> m = new LinkedHashMap<>();
                m.put("status",   String.valueOf(code));
                m.put("location", location);
                return m;
            }

            if (code >= 400) {
                String err = readStream(conn, true);
                conn.disconnect();
                throw new OpenHABException("HTTP " + code + ": " + err, code);
            }

            String responseBody = readStream(conn, false);
            String contentType  = conn.getContentType();
            conn.disconnect();

            if (responseBody == null || responseBody.isBlank()) {
                Map<String, String> m = new LinkedHashMap<>();
                m.put("status", String.valueOf(code));
                return m;
            }

            // Return raw string – caller (or user) decides how to parse
            return responseBody;

        } catch (OpenHABException e) {
            throw e;
        } catch (Exception e) {
            throw new OpenHABException("Request failed: " + e.getMessage(), e);
        }
    }

    private static String readStream(HttpURLConnection conn, boolean error) throws Exception {
        InputStream stream = error ? conn.getErrorStream() : conn.getInputStream();
        if (stream == null) return "";
        try (BufferedReader r = new BufferedReader(
                new InputStreamReader(stream, StandardCharsets.UTF_8))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = r.readLine()) != null) sb.append(line).append("\n");
            return sb.toString().trim();
        }
    }

    // ── SSE ───────────────────────────────────────────────────────────────────

    public SSEConnection executeSSE(String sseUrl) throws OpenHABException {
        try {
            URL url = new URL(sseUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Accept", "text/event-stream");
            conn.setConnectTimeout(8_000);
            conn.setReadTimeout(0);

            if (token != null && !token.isEmpty()) {
                conn.setRequestProperty("Authorization", "Bearer " + token);
            } else if (username != null && password != null) {
                String creds = Base64.getEncoder()
                    .encodeToString((username + ":" + password).getBytes(StandardCharsets.UTF_8));
                conn.setRequestProperty("Authorization", "Basic " + creds);
            }

            conn.connect();
            return new SSEConnection(conn);
        } catch (Exception e) {
            throw new OpenHABException("SSE connect failed: " + e.getMessage(), e);
        }
    }

    // ── Public HTTP helpers ───────────────────────────────────────────────────

    public Object get(String endpoint, Map<String, String> headers,
                      Map<String, String> params) throws OpenHABException {
        return executeRequest("GET", endpoint, headers, null, params);
    }

    public Object post(String endpoint, Map<String, String> headers,
                       String body, Map<String, String> params) throws OpenHABException {
        return executeRequest("POST", endpoint, headers, body, params);
    }

    public Object put(String endpoint, Map<String, String> headers,
                      String body, Map<String, String> params) throws OpenHABException {
        return executeRequest("PUT", endpoint, headers, body, params);
    }

    public Object delete(String endpoint, Map<String, String> headers,
                         String body, Map<String, String> params) throws OpenHABException {
        return executeRequest("DELETE", endpoint, headers, body, params);
    }

    // Convenience overloads
    public Object get(String endpoint)                              throws OpenHABException { return get(endpoint, null, null); }
    public Object get(String endpoint, Map<String, String> params) throws OpenHABException { return get(endpoint, null, params); }
    public Object post(String endpoint, String body)               throws OpenHABException { return post(endpoint, null, body, null); }
    public Object put(String endpoint, String body)                throws OpenHABException { return put(endpoint, null, body, null); }
    public Object delete(String endpoint)                          throws OpenHABException { return delete(endpoint, null, null, null); }

    // ── Static builder helpers ────────────────────────────────────────────────

    public static Map<String, String> headers(String... kv) {
        Map<String, String> m = new LinkedHashMap<>();
        for (int i = 0; i + 1 < kv.length; i += 2) m.put(kv[i], kv[i + 1]);
        return m;
    }

    public static Map<String, String> params(String... kv) {
        Map<String, String> m = new LinkedHashMap<>();
        for (int i = 0; i + 1 < kv.length; i += 2)
            if (kv[i + 1] != null) m.put(kv[i], kv[i + 1]);
        return m;
    }
}
