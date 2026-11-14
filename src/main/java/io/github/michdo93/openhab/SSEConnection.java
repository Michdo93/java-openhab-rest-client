package io.github.michdo93.openhab;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/**
 * An open Server-Sent Events stream – what the event methods ({@link ItemEvents},
 * {@link ThingEvents}, {@link Events}, {@link Sitemaps#getSitemapEvents}, …) return.
 *
 * <p>If the stream could not be opened, {@link #error()} returns the error object
 * ({@code {"error": "..."}}) and the stream yields nothing – the same information the Python
 * library returns instead of the stream.
 *
 * <pre>{@code
 * try (SSEConnection stream = new ItemEvents(client).ItemStateChangedEvent()) {
 *     if (stream.isError()) { System.out.println(Json.error(stream.error())); return; }
 *     for (Map<String, Object> event : stream.events()) {
 *         System.out.println(event.get("topic") + " " + Json.get(event, "payload", "value"));
 *     }
 * }
 * }</pre>
 *
 * <p>{@link #close()} ends the stream – also from another thread, which makes a blocked
 * {@code for} loop return.
 */
public class SSEConnection implements AutoCloseable, Iterable<String> {

    private final InputStream in;
    private final String url;
    private final Map<String, Object> error;
    private volatile boolean closed;

    SSEConnection(InputStream in, String url) {
        this.in = in;
        this.url = url;
        this.error = null;
    }

    private SSEConnection(Map<String, Object> error) {
        this.in = InputStream.nullInputStream();
        this.url = null;
        this.error = error;
        this.closed = true;
    }

    /** A stream that could not be opened. */
    static SSEConnection failed(Map<String, Object> error) {
        return new SSEConnection(error);
    }

    /** The error object if the stream could not be opened, otherwise {@code null}. */
    public Map<String, Object> error() {
        return error;
    }

    /** {@code true} if the stream could not be opened. */
    public boolean isError() {
        return error != null;
    }

    /** {@code true} while the stream is open. */
    public boolean isOpen() {
        return !closed;
    }

    /** The URL of the stream. */
    public String url() {
        return url;
    }

    /** Closes the stream; a {@code for} loop over it ends (also when called from another thread). */
    @Override
    public void close() {
        closed = true;
        try {
            in.close();
        } catch (IOException ignored) {
            // already closed
        }
    }

    /** The raw lines of the stream, each one as soon as it is complete (same as {@link #lines()}). */
    @Override
    public Iterator<String> iterator() {
        return new LineIterator();
    }

    /** The raw lines of the stream ({@code data: …}, {@code event: …}, empty lines). */
    public Iterable<String> lines() {
        return this;
    }

    /** The events as maps with decoded payload; ALIVE messages are skipped. */
    public Iterable<Map<String, Object>> events() {
        return SSE.iterSSEEvents(this, false);
    }

    /** The events as maps with decoded payload, optionally including ALIVE messages. */
    public Iterable<Map<String, Object>> events(boolean includeAlive) {
        return SSE.iterSSEEvents(this, includeAlive);
    }

    @Override
    public String toString() {
        return error != null ? "SSEConnection" + error : "SSEConnection[" + url + "]";
    }

    /** Reads byte by byte up to '\n', so that every line is handed out as soon as it is complete. */
    private final class LineIterator implements Iterator<String> {
        private String next;
        private boolean done;

        @Override
        public boolean hasNext() {
            if (next != null) {
                return true;
            }
            if (done) {
                return false;
            }
            next = readLine();
            if (next == null) {
                done = true;
            }
            return next != null;
        }

        @Override
        public String next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            String l = next;
            next = null;
            return l;
        }

        private String readLine() {
            ByteArrayOutputStream buf = new ByteArrayOutputStream();
            try {
                while (true) {
                    int b = in.read();
                    if (b < 0) {
                        return buf.size() > 0 ? buf.toString(StandardCharsets.UTF_8) : null;
                    }
                    if (b == '\n') {
                        String s = buf.toString(StandardCharsets.UTF_8);
                        return s.endsWith("\r") ? s.substring(0, s.length() - 1) : s;
                    }
                    buf.write(b);
                }
            } catch (IOException e) {
                // closed from another thread or connection lost: the stream simply ends
                closed = true;
                return null;
            }
        }
    }
}
