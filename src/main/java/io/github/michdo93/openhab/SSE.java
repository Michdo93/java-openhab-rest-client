package io.github.michdo93.openhab;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/**
 * Helpers for reading openHAB's Server-Sent Events streams – the counterparts of
 * {@code iterSSELines}, {@code parseSSEData} and {@code iterSSEEvents} in
 * python-openhab-rest-client.
 */
public final class SSE {

    private SSE() {
    }

    /** The lines of a stream, each one as soon as it has arrived. */
    public static Iterable<String> iterSSELines(SSEConnection stream) {
        return stream;
    }

    /**
     * Decodes one {@code data:} line of the openHAB event stream.
     *
     * @return the event as map with the payload already decoded (JSON in JSON), the raw map for
     *         control messages such as {@code {"type": "ALIVE"}}, or {@code null} for all other
     *         lines ({@code event:}, comments, empty lines)
     */
    @SuppressWarnings("unchecked")
    public static Map<String, Object> parseSSEData(String line) {
        if (line == null || !line.startsWith("data:")) {
            return null;
        }
        Object event;
        try {
            event = Json.parse(line.substring(5).trim());
        } catch (IllegalArgumentException e) {
            return null;
        }
        if (!(event instanceof Map)) {
            return null;
        }
        Map<String, Object> m = (Map<String, Object>) event;
        Object payload = m.get("payload");
        if (payload instanceof String) {
            try {
                m.put("payload", Json.parse((String) payload));
            } catch (IllegalArgumentException ignored) {
                // plain text payload stays a string
            }
        }
        return m;
    }

    /**
     * The events of a stream as maps with decoded payload.
     *
     * @param stream       the stream returned by e.g. {@code new ItemEvents(client).ItemStateChangedEvent()}
     * @param includeAlive also yield ALIVE messages (and other events without {@code topic},
     *                     such as sitemap widget events)
     */
    public static Iterable<Map<String, Object>> iterSSEEvents(SSEConnection stream, boolean includeAlive) {
        return () -> new Iterator<Map<String, Object>>() {
            private final Iterator<String> lines = stream.iterator();
            private Map<String, Object> next;

            @Override
            public boolean hasNext() {
                while (next == null && lines.hasNext()) {
                    Map<String, Object> e = parseSSEData(lines.next());
                    if (e != null && (e.containsKey("topic") || includeAlive)) {
                        next = e;
                    }
                }
                return next != null;
            }

            @Override
            public Map<String, Object> next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Map<String, Object> e = next;
                next = null;
                return e;
            }
        };
    }

    public static Iterable<Map<String, Object>> iterSSEEvents(SSEConnection stream) {
        return iterSSEEvents(stream, false);
    }
}
