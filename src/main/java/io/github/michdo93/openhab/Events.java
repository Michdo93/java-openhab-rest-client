package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;

/**
 * <p>Generated from Events.py of python-openhab-rest-client (tools/py2java.py).
 */
@SuppressWarnings({"unused", "unchecked"})
public class Events {

    private final OpenHABClient client;

    /**
     * Initializes the Events class with an OpenHABClient object.
     *
     * @param client an instance of OpenHABClient that is used for REST-API communication
     */
    public Events(OpenHABClient client) {
        this.client = client;
    }

    /**
     * Get all available events, optionally filtered by topic.
     *
     * @param topics: A comma-separated list of topics to filter the events by
     *                (e.g. "openhab/items/* /statechanged,openhab/things/* /statuschanged").
     *                The wildcard * also matches slashes.
     *
     * @return A SSE stream of events (requests.Response) or {"error": ...}.
     */
    public SSEConnection getEvents(String topics) {
        return Py.openStream(this.client, topics, null, null, Py.dictAny(400, "Topic is empty or contains invalid characters."));
    }

    /** Like {@link #getEvents(String)} with default values for the remaining parameters. */
    public SSEConnection getEvents() {
        return getEvents(null);
    }

    /**
     * Initiates a new item state tracker connection.
     *
     * The first event of the stream carries the connection ID, which is needed for
     * updateSSEConnectionItems().
     *
     * @return A SSE stream (requests.Response) or {"error": ...}.
     */
    public SSEConnection initiateStateTracker() {
        return Py.openStream(this.client, null, "/rest/events/states", Py.dict("Accept", "*/*"), null);
    }

    /**
     * Changes the list of items a SSE connection will receive state updates for.
     *
     * @param connectionID: The ID of the existing connection.
     * @param items: A list of item names to subscribe to for state updates.
     *
     * @return A success message when the update is completed.
     */
    public Object updateSSEConnectionItems(String connectionID, List<?> items) {
        Object response = null, statusCode = null;
        try {
            response = this.client.post(("/events/states/" + Py.str(connectionID)), Py.m(Py.dict("Content-Type", "application/json")), Py.dumps(items), null);
            if (Py.isStatus(response)) {
                statusCode = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            statusCode = err.status;
            if (Py.eq(statusCode, 404)) {
                return Py.dict("error", "Unknown connectionID.");
            }
            return Py.dict("error", ("HTTP error " + Py.str(statusCode) + ": " + Py.str(Py.str(err))));
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(statusCode, 200)) {
            return Py.dict("message", "OK");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(statusCode)));
    }
}
