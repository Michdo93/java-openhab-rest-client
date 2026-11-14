package io.github.michdo93.openhab;

import java.util.LinkedHashMap;

/**
 * Marker for responses without a body (e.g. {@code 200 OK} with an empty body,
 * {@code 201 Created}, {@code 202 Accepted}).
 *
 * <p>It is a plain map with the keys {@code status} (HTTP status code) and, if the server sent
 * one, {@code location}. Because it is its own type, it can never be confused with a JSON
 * response that happens to contain a {@code status} field (e.g. a thing status or a rule).
 */
public class StatusResponse extends LinkedHashMap<String, Object> {

    private static final long serialVersionUID = 1L;

    public StatusResponse(int status) {
        put("status", status);
    }

    /** The HTTP status code. */
    public int status() {
        return (Integer) get("status");
    }
}
