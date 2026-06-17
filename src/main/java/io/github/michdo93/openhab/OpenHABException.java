package io.github.michdo93.openhab;

/**
 * Exception thrown by the openHAB REST client when an HTTP or connection error occurs.
 */
public class OpenHABException extends Exception {

    private final int statusCode;

    public OpenHABException(String message, int statusCode) {
        super(message);
        this.statusCode = statusCode;
    }

    public OpenHABException(String message, Throwable cause) {
        super(message, cause);
        this.statusCode = -1;
    }

    public OpenHABException(String message) {
        super(message);
        this.statusCode = -1;
    }

    /** HTTP status code, or -1 if not applicable. */
    public int getStatusCode() { return statusCode; }
}
