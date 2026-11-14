package io.github.michdo93.openhab;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

/**
 * Runtime helpers for the REST classes generated from python-openhab-rest-client
 * (tools/py2java.py). They reproduce the Python semantics the generated code relies on
 * (truthiness, {@code ==} between numbers, {@code str()}, dict access).
 * Not part of the public API.
 */
final class Py {

    private Py() {
    }

    // ── Values ─────────────────────────────────────────────────────────────────

    static boolean truthy(Object v) {
        if (v == null) {
            return false;
        }
        if (v instanceof Boolean) {
            return (Boolean) v;
        }
        if (v instanceof String) {
            return !((String) v).isEmpty();
        }
        if (v instanceof Number) {
            return ((Number) v).doubleValue() != 0;
        }
        if (v instanceof Map) {
            return !((Map<?, ?>) v).isEmpty();
        }
        if (v instanceof Collection) {
            return !((Collection<?>) v).isEmpty();
        }
        return true;
    }

    /** Python's {@code a or b}: the first truthy value, otherwise the last one. */
    static Object or(Object a, Object b) {
        return truthy(a) ? a : b;
    }

    /** Python's {@code a and b}. */
    static Object and(Object a, Object b) {
        return truthy(a) ? b : a;
    }

    static boolean eq(Object a, Object b) {
        if (a == b) {
            return true;
        }
        if (a == null || b == null) {
            return false;
        }
        if (a instanceof Number && b instanceof Number) {
            return ((Number) a).doubleValue() == ((Number) b).doubleValue();
        }
        return a.equals(b);
    }

    static int cmp(Object a, Object b) {
        return Double.compare(((Number) a).doubleValue(), ((Number) b).doubleValue());
    }

    /** Python's {@code str()}. */
    static String str(Object v) {
        if (v == null) {
            return "None";
        }
        if (v instanceof Boolean) {
            return (Boolean) v ? "True" : "False";
        }
        if (v instanceof Map || v instanceof Collection) {
            return Json.stringify(v);
        }
        if (v instanceof Throwable) {
            String m = ((Throwable) v).getMessage();
            return m == null ? v.getClass().getSimpleName() : m;
        }
        return String.valueOf(v);
    }

    static String lower(Object s) {
        return str(s).toLowerCase();
    }

    static String strip(Object s) {
        return str(s).strip();
    }

    static String rstrip(Object s, String chars) {
        String t = str(s);
        int end = t.length();
        while (end > 0 && chars.indexOf(t.charAt(end - 1)) >= 0) {
            end--;
        }
        return t.substring(0, end);
    }

    static List<Object> split(Object s, String sep) {
        List<Object> out = new ArrayList<>();
        String t = str(s);
        int from = 0;
        while (true) {
            int i = t.indexOf(sep, from);
            if (i < 0) {
                out.add(t.substring(from));
                return out;
            }
            out.add(t.substring(from, i));
            from = i + sep.length();
        }
    }

    static String join(String sep, Object items) {
        StringJoiner j = new StringJoiner(sep);
        for (Object o : (Collection<?>) items) {
            j.add(str(o));
        }
        return j.toString();
    }

    static int len(Object v) {
        if (v instanceof String) {
            return ((String) v).length();
        }
        if (v instanceof Map) {
            return ((Map<?, ?>) v).size();
        }
        return ((Collection<?>) v).size();
    }

    // ── Types ──────────────────────────────────────────────────────────────────

    static boolean isDict(Object v) {
        return v instanceof Map;
    }

    static boolean isList(Object v) {
        return v instanceof List || v instanceof Object[];
    }

    static boolean isStr(Object v) {
        return v instanceof String;
    }

    static boolean isBool(Object v) {
        return v instanceof Boolean;
    }

    static boolean isStatus(Object v) {
        return v instanceof StatusResponse;
    }

    // ── Containers ─────────────────────────────────────────────────────────────

    /** Dictionary literal; {@code null} values are kept (like Python). */
    static Map<String, Object> dict(Object... kv) {
        Map<String, Object> m = new LinkedHashMap<>();
        for (int i = 0; i + 1 < kv.length; i += 2) {
            m.put((String) kv[i], kv[i + 1]);
        }
        return m;
    }

    /** Dictionary literal with non-string keys (e.g. HTTP status codes). */
    static Map<Object, Object> dictAny(Object... kv) {
        Map<Object, Object> m = new LinkedHashMap<>();
        for (int i = 0; i + 1 < kv.length; i += 2) {
            m.put(kv[i], kv[i + 1]);
        }
        return m;
    }

    /** {@code dict(x)}: a shallow copy. */
    static Map<String, Object> copy(Object m) {
        Map<String, Object> out = new LinkedHashMap<>();
        if (m != null) {
            for (Map.Entry<?, ?> e : ((Map<?, ?>) m).entrySet()) {
                out.put(String.valueOf(e.getKey()), e.getValue());
            }
        }
        return out;
    }

    /** {@code {k: v for k, v in m.items() if v is not None}}. */
    static Map<String, Object> withoutNone(Object m) {
        Map<String, Object> out = new LinkedHashMap<>();
        for (Map.Entry<?, ?> e : ((Map<?, ?>) m).entrySet()) {
            if (e.getValue() != null) {
                out.put(String.valueOf(e.getKey()), e.getValue());
            }
        }
        return out;
    }

    static List<Object> list(Object... values) {
        List<Object> l = new ArrayList<>();
        for (Object v : values) {
            l.add(v);
        }
        return l;
    }

    /** Unchecked cast for maps passed on to the client. */
    @SuppressWarnings("unchecked")
    static Map<String, Object> m(Object v) {
        return (Map<String, Object>) v;
    }

    /** Iterates over a list (or the keys of a map, like Python). */
    static Iterable<?> iter(Object v) {
        if (v instanceof Map) {
            return ((Map<?, ?>) v).keySet();
        }
        if (v instanceof Object[]) {
            return java.util.Arrays.asList((Object[]) v);
        }
        return (Iterable<?>) v;
    }

    /** {@code obj[key]}. */
    static Object get(Object obj, Object key) {
        if (obj instanceof Map) {
            return ((Map<?, ?>) obj).get(key);
        }
        if (obj instanceof List && key instanceof Number) {
            List<?> l = (List<?>) obj;
            int i = ((Number) key).intValue();
            return l.get(i < 0 ? i + l.size() : i);
        }
        if (obj instanceof String && key instanceof Number) {
            String s = (String) obj;
            int i = ((Number) key).intValue();
            return String.valueOf(s.charAt(i < 0 ? i + s.length() : i));
        }
        throw new IllegalArgumentException("cannot index " + obj + " with " + key);
    }

    /** {@code dict.get(key, default)}. */
    static Object getOr(Object obj, Object key, Object dflt) {
        if (obj instanceof Map && ((Map<?, ?>) obj).containsKey(key)) {
            return ((Map<?, ?>) obj).get(key);
        }
        return dflt;
    }

    @SuppressWarnings("unchecked")
    static void set(Object obj, Object key, Object value) {
        ((Map<Object, Object>) obj).put(key, value);
    }

    static boolean contains(Object container, Object x) {
        if (container instanceof Map) {
            return ((Map<?, ?>) container).containsKey(x);
        }
        if (container instanceof Collection) {
            for (Object o : (Collection<?>) container) {
                if (eq(o, x)) {
                    return true;
                }
            }
            return false;
        }
        if (container instanceof String) {
            return ((String) container).contains(str(x));
        }
        return false;
    }

    // ── URLs and JSON ──────────────────────────────────────────────────────────

    /** {@code urllib.parse.quote(s)} with {@code safe="/"}. */
    static String quote(Object s) {
        return URLEncoder.encode(str(s), StandardCharsets.UTF_8).replace("+", "%20")
                .replace("%2F", "/").replace("%7E", "~");
    }

    /** {@code urllib.parse.quote(s, safe="")}. */
    static String quoteAll(Object s) {
        return URLEncoder.encode(str(s), StandardCharsets.UTF_8).replace("+", "%20").replace("%7E", "~");
    }

    static String urlencode(Object params) {
        @SuppressWarnings("unchecked")
        Map<String, ?> m = (Map<String, ?>) params;
        StringJoiner j = new StringJoiner("&");
        for (Map.Entry<String, ?> e : m.entrySet()) {
            j.add(URLEncoder.encode(e.getKey(), StandardCharsets.UTF_8) + "="
                    + URLEncoder.encode(str(e.getValue()), StandardCharsets.UTF_8));
        }
        return j.toString();
    }

    /** {@code json.dumps(v)}. */
    static String dumps(Object v) {
        return Json.stringify(v);
    }

    // ── Errors and options ─────────────────────────────────────────────────────

    /** The value of an option, converted to the parameter type. */
    @SuppressWarnings("unchecked")
    static <T> T opt(Map<String, ?> options, String name, Class<T> type) {
        if (options == null || !options.containsKey(name)) {
            return null;
        }
        Object v = options.get(name);
        if (v == null || type.isInstance(v)) {
            return (T) v;
        }
        if (type == String.class) {
            return (T) String.valueOf(v);
        }
        if (type == Integer.class && v instanceof Number) {
            return (T) Integer.valueOf(((Number) v).intValue());
        }
        if (type == Double.class && v instanceof Number) {
            return (T) Double.valueOf(((Number) v).doubleValue());
        }
        if (type == Boolean.class && v instanceof String) {
            return (T) Boolean.valueOf((String) v);
        }
        throw new IllegalArgumentException("Option '" + name + "' must be " + type.getSimpleName()
                + ", not " + v.getClass().getSimpleName());
    }

    /** Rejects unknown option names (typos would otherwise be ignored silently). */
    static void checkOptions(Map<String, ?> options, String method, String... allowed) {
        if (options == null) {
            return;
        }
        List<String> ok = java.util.Arrays.asList(allowed);
        for (String k : options.keySet()) {
            if (!ok.contains(k)) {
                throw new IllegalArgumentException(method + ": unknown option '" + k + "', allowed: " + ok);
            }
        }
    }

    // ── Event streams ──────────────────────────────────────────────────────────

    /**
     * Opens an SSE stream and translates errors into an error object (Events.py: _openStream).
     */
    static SSEConnection openStream(OpenHABClient client, Object topics, Object path, Object headers,
                                    Object errors) {
        Map<?, ?> errs = errors == null ? Map.of() : (Map<?, ?>) errors;
        @SuppressWarnings("unchecked")
        Map<String, ?> h = (Map<String, ?>) headers;
        try {
            return client.executeSSE(path == null ? "/rest/events" : str(path), h,
                    truthy(topics) ? dict("topics", topics) : null);
        } catch (OpenHABHTTPError err) {
            for (Map.Entry<?, ?> e : errs.entrySet()) {
                if (eq(e.getKey(), err.status)) {
                    return SSEConnection.failed(dict("error", e.getValue()));
                }
            }
            return SSEConnection.failed(dict("error", "HTTP error " + err.status + ": " + err.getMessage()));
        } catch (OpenHABRequestException err) {
            return SSEConnection.failed(dict("error", "Request error: " + err.getMessage()));
        }
    }

    /** Wraps a result that should be a stream; anything else (an error object) becomes a failed stream. */
    @SuppressWarnings("unchecked")
    static SSEConnection stream(Object v) {
        if (v instanceof SSEConnection) {
            return (SSEConnection) v;
        }
        if (v instanceof Map) {
            return SSEConnection.failed((Map<String, Object>) v);
        }
        return SSEConnection.failed(dict("error", "Unexpected response: " + str(v)));
    }
}
