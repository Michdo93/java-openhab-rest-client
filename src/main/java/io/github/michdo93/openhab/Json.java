package io.github.michdo93.openhab;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Minimal JSON support without external dependencies.
 *
 * <p>The library returns JSON exactly as the Python reference does: objects become
 * {@code Map<String, Object>} (insertion order kept), arrays become {@code List<Object>},
 * numbers become {@link Long}, {@link Double} or {@link BigDecimal}, and {@code null}
 * stays {@code null}.
 *
 * <pre>{@code
 * Object answer = items.getItem("Wohnzimmer_Licht");
 * if (Json.isError(answer)) {
 *     System.out.println(Json.error(answer));
 * } else {
 *     Map<String, Object> item = Json.map(answer);
 *     System.out.println(item.get("state"));
 * }
 * }</pre>
 */
public final class Json {

    private Json() {
    }

    // ── Results of the library ─────────────────────────────────────────────────

    /** {@code true} if a result of this library is an error object {@code {"error": ...}}. */
    public static boolean isError(Object result) {
        return result instanceof Map && ((Map<?, ?>) result).containsKey("error")
                && !(result instanceof StatusResponse);
    }

    /** The error text of an error object, otherwise {@code null}. */
    public static String error(Object result) {
        if (!isError(result)) {
            return null;
        }
        Object e = ((Map<?, ?>) result).get("error");
        if (e instanceof Map && ((Map<?, ?>) e).get("message") != null) {
            return String.valueOf(((Map<?, ?>) e).get("message"));
        }
        return String.valueOf(e);
    }

    /**
     * Casts a result to a JSON object.
     *
     * @throws IllegalStateException with the error text if the result is an error object,
     *                               or if it is not a JSON object
     */
    @SuppressWarnings("unchecked")
    public static Map<String, Object> map(Object result) {
        if (isError(result)) {
            throw new IllegalStateException(error(result));
        }
        if (!(result instanceof Map)) {
            throw new IllegalStateException("Not a JSON object: " + abbreviate(result));
        }
        return (Map<String, Object>) result;
    }

    /**
     * Casts a result to a JSON array whose elements are objects (e.g. items, things, rules).
     *
     * @throws IllegalStateException with the error text if the result is an error object
     */
    @SuppressWarnings("unchecked")
    public static List<Map<String, Object>> list(Object result) {
        if (isError(result)) {
            throw new IllegalStateException(error(result));
        }
        if (!(result instanceof List)) {
            throw new IllegalStateException("Not a JSON array: " + abbreviate(result));
        }
        return (List<Map<String, Object>>) result;
    }

    /** Casts a result to a JSON array of any elements. */
    @SuppressWarnings("unchecked")
    public static List<Object> array(Object result) {
        if (isError(result)) {
            throw new IllegalStateException(error(result));
        }
        if (!(result instanceof List)) {
            throw new IllegalStateException("Not a JSON array: " + abbreviate(result));
        }
        return (List<Object>) result;
    }

    /**
     * Follows a path of keys and indices, e.g. {@code Json.get(thing, "statusInfo", "status")}
     * or {@code Json.get(data, "data", 0, "state")}. Returns {@code null} if a step is missing.
     */
    public static Object get(Object value, Object... path) {
        Object cur = value;
        for (Object step : path) {
            if (cur instanceof Map && step instanceof String) {
                cur = ((Map<?, ?>) cur).get(step);
            } else if (cur instanceof List && step instanceof Integer) {
                List<?> l = (List<?>) cur;
                int i = (Integer) step;
                if (i < 0) {
                    i += l.size();
                }
                cur = i >= 0 && i < l.size() ? l.get(i) : null;
            } else {
                return null;
            }
        }
        return cur;
    }

    /** Like {@link #get(Object, Object...)}, but as text ({@code null} stays {@code null}). */
    public static String str(Object value, Object... path) {
        Object v = get(value, path);
        return v == null ? null : String.valueOf(v);
    }

    private static String abbreviate(Object o) {
        String s = String.valueOf(o);
        return s.length() > 120 ? s.substring(0, 120) + "…" : s;
    }

    // ── Writing ────────────────────────────────────────────────────────────────

    /** Serializes maps, lists, arrays, strings, numbers, booleans and {@code null} to JSON. */
    public static String stringify(Object value) {
        StringBuilder sb = new StringBuilder();
        write(sb, value, null, 0);
        return sb.toString();
    }

    /** Like {@link #stringify(Object)}, indented by {@code indent} spaces per level. */
    public static String stringify(Object value, int indent) {
        StringBuilder sb = new StringBuilder();
        write(sb, value, indent > 0 ? " ".repeat(indent) : null, 0);
        return sb.toString();
    }

    private static void newline(StringBuilder sb, String indent, int level) {
        if (indent != null) {
            sb.append('\n');
            for (int i = 0; i < level; i++) {
                sb.append(indent);
            }
        }
    }

    private static void write(StringBuilder sb, Object v, String indent, int level) {
        if (v == null) {
            sb.append("null");
        } else if (v instanceof String || v instanceof Character || v instanceof Enum) {
            quote(sb, v.toString());
        } else if (v instanceof Boolean) {
            sb.append(v);
        } else if (v instanceof Double || v instanceof Float) {
            double d = ((Number) v).doubleValue();
            if (Double.isNaN(d) || Double.isInfinite(d)) {
                sb.append("null");
            } else if (d == Math.rint(d) && Math.abs(d) < 1e15) {
                sb.append((long) d).append(".0");
            } else {
                sb.append(v);
            }
        } else if (v instanceof Number) {
            sb.append(v);
        } else if (v instanceof Map) {
            Map<?, ?> m = (Map<?, ?>) v;
            if (m.isEmpty()) {
                sb.append("{}");
                return;
            }
            sb.append('{');
            boolean first = true;
            for (Map.Entry<?, ?> e : m.entrySet()) {
                if (!first) {
                    sb.append(',');
                }
                first = false;
                newline(sb, indent, level + 1);
                quote(sb, String.valueOf(e.getKey()));
                sb.append(indent != null ? ": " : ":");
                write(sb, e.getValue(), indent, level + 1);
            }
            newline(sb, indent, level);
            sb.append('}');
        } else if (v instanceof Collection || v instanceof Object[]) {
            Iterator<?> it = v instanceof Collection ? ((Collection<?>) v).iterator()
                    : java.util.Arrays.asList((Object[]) v).iterator();
            if (!it.hasNext()) {
                sb.append("[]");
                return;
            }
            sb.append('[');
            boolean first = true;
            while (it.hasNext()) {
                if (!first) {
                    sb.append(',');
                }
                first = false;
                newline(sb, indent, level + 1);
                write(sb, it.next(), indent, level + 1);
            }
            newline(sb, indent, level);
            sb.append(']');
        } else {
            quote(sb, v.toString());
        }
    }

    private static void quote(StringBuilder sb, String s) {
        sb.append('"');
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case '"': sb.append("\\\""); break;
                case '\\': sb.append("\\\\"); break;
                case '\n': sb.append("\\n"); break;
                case '\r': sb.append("\\r"); break;
                case '\t': sb.append("\\t"); break;
                case '\b': sb.append("\\b"); break;
                case '\f': sb.append("\\f"); break;
                default:
                    if (c < 0x20) {
                        sb.append(String.format("\\u%04x", (int) c));
                    } else {
                        sb.append(c);
                    }
            }
        }
        sb.append('"');
    }

    // ── Reading ────────────────────────────────────────────────────────────────

    /**
     * Parses JSON text.
     *
     * @throws IllegalArgumentException if the text is not valid JSON
     */
    public static Object parse(String text) {
        Parser p = new Parser(text);
        p.ws();
        Object v = p.value();
        p.ws();
        if (p.i != text.length()) {
            throw p.fail("unexpected data after JSON value");
        }
        return v;
    }

    private static final class Parser {
        final String s;
        int i;

        Parser(String s) {
            this.s = s;
        }

        IllegalArgumentException fail(String what) {
            return new IllegalArgumentException("Invalid JSON at position " + i + ": " + what);
        }

        void ws() {
            while (i < s.length()) {
                char c = s.charAt(i);
                if (c == ' ' || c == '\n' || c == '\r' || c == '\t') {
                    i++;
                } else {
                    break;
                }
            }
        }

        Object value() {
            if (i >= s.length()) {
                throw fail("unexpected end");
            }
            char c = s.charAt(i);
            switch (c) {
                case '{': return object();
                case '[': return array();
                case '"': return string();
                case 't': return literal("true", Boolean.TRUE);
                case 'f': return literal("false", Boolean.FALSE);
                case 'n': return literal("null", null);
                default:
                    if (c == '-' || (c >= '0' && c <= '9')) {
                        return number();
                    }
                    throw fail("unexpected character '" + c + "'");
            }
        }

        Object literal(String word, Object v) {
            if (!s.startsWith(word, i)) {
                throw fail("expected " + word);
            }
            i += word.length();
            return v;
        }

        Map<String, Object> object() {
            Map<String, Object> m = new LinkedHashMap<>();
            i++;
            ws();
            if (i < s.length() && s.charAt(i) == '}') {
                i++;
                return m;
            }
            while (true) {
                ws();
                if (i >= s.length() || s.charAt(i) != '"') {
                    throw fail("expected key");
                }
                String k = string();
                ws();
                if (i >= s.length() || s.charAt(i) != ':') {
                    throw fail("expected ':'");
                }
                i++;
                ws();
                m.put(k, value());
                ws();
                if (i >= s.length()) {
                    throw fail("unexpected end");
                }
                char c = s.charAt(i++);
                if (c == '}') {
                    return m;
                }
                if (c != ',') {
                    throw fail("expected ',' or '}'");
                }
            }
        }

        List<Object> array() {
            List<Object> l = new ArrayList<>();
            i++;
            ws();
            if (i < s.length() && s.charAt(i) == ']') {
                i++;
                return l;
            }
            while (true) {
                ws();
                l.add(value());
                ws();
                if (i >= s.length()) {
                    throw fail("unexpected end");
                }
                char c = s.charAt(i++);
                if (c == ']') {
                    return l;
                }
                if (c != ',') {
                    throw fail("expected ',' or ']'");
                }
            }
        }

        String string() {
            StringBuilder sb = new StringBuilder();
            i++;
            while (true) {
                if (i >= s.length()) {
                    throw fail("unterminated string");
                }
                char c = s.charAt(i++);
                if (c == '"') {
                    return sb.toString();
                }
                if (c != '\\') {
                    sb.append(c);
                    continue;
                }
                if (i >= s.length()) {
                    throw fail("unterminated escape");
                }
                char e = s.charAt(i++);
                switch (e) {
                    case '"': sb.append('"'); break;
                    case '\\': sb.append('\\'); break;
                    case '/': sb.append('/'); break;
                    case 'b': sb.append('\b'); break;
                    case 'f': sb.append('\f'); break;
                    case 'n': sb.append('\n'); break;
                    case 'r': sb.append('\r'); break;
                    case 't': sb.append('\t'); break;
                    case 'u':
                        if (i + 4 > s.length()) {
                            throw fail("bad unicode escape");
                        }
                        sb.append((char) Integer.parseInt(s.substring(i, i + 4), 16));
                        i += 4;
                        break;
                    default:
                        throw fail("bad escape \\" + e);
                }
            }
        }

        Object number() {
            int start = i;
            if (s.charAt(i) == '-') {
                i++;
            }
            boolean decimal = false;
            while (i < s.length()) {
                char c = s.charAt(i);
                if (c >= '0' && c <= '9') {
                    i++;
                } else if (c == '.' || c == 'e' || c == 'E' || c == '+' || c == '-') {
                    decimal = true;
                    i++;
                } else {
                    break;
                }
            }
            String t = s.substring(start, i);
            try {
                if (!decimal) {
                    BigInteger b = new BigInteger(t);
                    return b.bitLength() < 64 ? (Object) b.longValue() : new BigDecimal(b);
                }
                double d = Double.parseDouble(t);
                return Double.isInfinite(d) ? new BigDecimal(t) : (Object) d;
            } catch (NumberFormatException e) {
                throw fail("bad number " + t);
            }
        }
    }
}
