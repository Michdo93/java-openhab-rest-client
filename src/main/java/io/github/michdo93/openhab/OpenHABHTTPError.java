package io.github.michdo93.openhab;

/**
 * Thrown by {@link OpenHABClient#get}, {@link OpenHABClient#post}, {@link OpenHABClient#put},
 * {@link OpenHABClient#delete} and {@link OpenHABClient#executeSSE} for 4xx/5xx responses.
 *
 * <p>The REST classes of this library catch it and return {@code {"error": "..."}} instead,
 * exactly like python-openhab-rest-client. You only see it when calling the client directly.
 * Like requests' HTTPError it is a subclass of {@link OpenHABRequestException}.
 */
public class OpenHABHTTPError extends OpenHABRequestException {

    private static final long serialVersionUID = 1L;

    /** HTTP status code. */
    public final int status;
    /** The error message openHAB sent in the body, or an empty string. */
    public final String openhabMessage;

    public OpenHABHTTPError(String message, int status, String openhabMessage) {
        super(message, null);
        this.status = status;
        this.openhabMessage = openhabMessage == null ? "" : openhabMessage;
    }
}
