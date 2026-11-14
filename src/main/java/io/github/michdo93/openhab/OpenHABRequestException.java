package io.github.michdo93.openhab;

/**
 * Thrown by the low-level methods of {@link OpenHABClient} when no HTTP answer arrives at all
 * (server not reachable, timeout, invalid URL). The REST classes return
 * {@code {"error": "Request error: ..."}} instead.
 */
public class OpenHABRequestException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public OpenHABRequestException(String message, Throwable cause) {
        super(message, cause);
    }
}
