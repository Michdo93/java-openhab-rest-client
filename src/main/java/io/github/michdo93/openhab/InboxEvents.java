package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;

/**
 * <p>Generated from Events.py of python-openhab-rest-client (tools/py2java.py).
 */
@SuppressWarnings({"unused", "unchecked"})
public class InboxEvents {

    private final OpenHABClient client;

    /**
     * Initializes the InboxEvents class with an OpenHABClient object.
     *
     * @param client an instance of OpenHABClient that is used for REST-API communication
     */
    public InboxEvents(OpenHABClient client) {
        this.client = client;
    }

    /**
     * Get events for added things in the inbox.
     *
     * @param thingUID: The UID of the thing (default is "*").
     *
     * @return A SSE stream of added inbox events.
     */
    public SSEConnection InboxAddedEvent(String thingUID) {
        if (thingUID == null) {
            thingUID = "*";
        }
        return Py.openStream(this.client, ("openhab/inbox/" + Py.str(thingUID) + "/added"), null, null, null);
    }

    /** Like {@link #InboxAddedEvent(String)} with default values for the remaining parameters. */
    public SSEConnection InboxAddedEvent() {
        return InboxAddedEvent(null);
    }

    /**
     * Get events for removed things in the inbox.
     *
     * @param thingUID: The UID of the thing (default is "*").
     *
     * @return A SSE stream of removed inbox events.
     */
    public SSEConnection InboxRemovedEvent(String thingUID) {
        if (thingUID == null) {
            thingUID = "*";
        }
        return Py.openStream(this.client, ("openhab/inbox/" + Py.str(thingUID) + "/removed"), null, null, null);
    }

    /** Like {@link #InboxRemovedEvent(String)} with default values for the remaining parameters. */
    public SSEConnection InboxRemovedEvent() {
        return InboxRemovedEvent(null);
    }

    /**
     * Get events for updated things in the inbox.
     *
     * @param thingUID: The UID of the thing (default is "*").
     *
     * @return A SSE stream of updated inbox events.
     */
    public SSEConnection InboxUpdatedEvent(String thingUID) {
        if (thingUID == null) {
            thingUID = "*";
        }
        return Py.openStream(this.client, ("openhab/inbox/" + Py.str(thingUID) + "/updated"), null, null, null);
    }

    /** Like {@link #InboxUpdatedEvent(String)} with default values for the remaining parameters. */
    public SSEConnection InboxUpdatedEvent() {
        return InboxUpdatedEvent(null);
    }
}
