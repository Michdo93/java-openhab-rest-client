package io.github.michdo93.openhab;

import java.io.BufferedReader;
import java.io.Closeable;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Wraps an active Server-Sent Events (SSE) HTTP connection.
 *
 * <p>Implements {@link Iterable} so it can be used in a for-each loop:
 *
 * <pre>{@code
 * try (SSEConnection sse = itemEvents.ItemStateChangedEvent("testSwitch")) {
 *     for (String data : sse) {
 *         System.out.println(data);   // raw JSON payload after "data: "
 *     }
 * }
 * }</pre>
 *
 * <p>Or use the blocking {@link #nextEvent()} / {@link #hasNextEvent()} pattern
 * if you need to control the loop manually.
 *
 * <p>Always close the connection when done, e.g. via try-with-resources.
 */
public class SSEConnection implements Iterable<String>, Closeable {

    private final HttpURLConnection connection;
    private final BufferedReader    reader;
    private       boolean           closed = false;

    SSEConnection(HttpURLConnection connection) throws Exception {
        this.connection = connection;
        this.reader     = new BufferedReader(
                new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8));
    }

    /**
     * Returns the next {@code data:} payload from the stream, blocking until
     * an event arrives or the stream ends.
     *
     * @return The raw data string (everything after "data: "), or {@code null} if the stream ended.
     */
    public String nextEvent() {
        if (closed) return null;
        try {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("data: ")) {
                    return line.substring(6).trim();
                }
            }
        } catch (Exception ignored) {}
        return null;
    }

    /** Returns {@code true} if the connection is still open. */
    public boolean hasNextEvent() { return !closed; }

    /** Closes the SSE stream and underlying HTTP connection. */
    @Override
    public void close() {
        closed = true;
        try { reader.close(); }     catch (Exception ignored) {}
        connection.disconnect();
    }

    /** Allows use in for-each loops. Each element is a raw data payload. */
    @Override
    public Iterator<String> iterator() {
        return new Iterator<>() {
            private String next = null;
            private boolean done = false;

            @Override public boolean hasNext() {
                if (done) return false;
                if (next != null) return true;
                next = nextEvent();
                if (next == null) { done = true; return false; }
                return true;
            }

            @Override public String next() {
                if (!hasNext()) throw new NoSuchElementException();
                String result = next;
                next = null;
                return result;
            }
        };
    }
}
