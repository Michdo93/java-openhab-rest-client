package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;

/**
 * <p>Generated from Events.py of python-openhab-rest-client (tools/py2java.py).
 */
@SuppressWarnings({"unused", "unchecked"})
public class ThingEvents {

    private final OpenHABClient client;

    /**
     * Initializes the ThingEvents class with an OpenHABClient object.
     *
     * @param client an instance of OpenHABClient that is used for REST-API communication
     */
    public ThingEvents(OpenHABClient client) {
        this.client = client;
    }

    /**
     * Get events for added things.
     *
     * @param thingUID: The UID of the thing (default is "*").
     *
     * @return A SSE stream of added thing events.
     */
    public SSEConnection ThingAddedEvent(String thingUID) {
        if (thingUID == null) {
            thingUID = "*";
        }
        return Py.openStream(this.client, ("openhab/things/" + Py.str(thingUID) + "/added"), null, null, null);
    }

    /** Like {@link #ThingAddedEvent(String)} with default values for the remaining parameters. */
    public SSEConnection ThingAddedEvent() {
        return ThingAddedEvent(null);
    }

    /**
     * Get events for removed things.
     *
     * @param thingUID: The UID of the thing (default is "*").
     *
     * @return A SSE stream of removed thing events.
     */
    public SSEConnection ThingRemovedEvent(String thingUID) {
        if (thingUID == null) {
            thingUID = "*";
        }
        return Py.openStream(this.client, ("openhab/things/" + Py.str(thingUID) + "/removed"), null, null, null);
    }

    /** Like {@link #ThingRemovedEvent(String)} with default values for the remaining parameters. */
    public SSEConnection ThingRemovedEvent() {
        return ThingRemovedEvent(null);
    }

    /**
     * Get events for updated things.
     *
     * @param thingUID: The UID of the thing (default is "*").
     *
     * @return A SSE stream of updated thing events.
     */
    public SSEConnection ThingUpdatedEvent(String thingUID) {
        if (thingUID == null) {
            thingUID = "*";
        }
        return Py.openStream(this.client, ("openhab/things/" + Py.str(thingUID) + "/updated"), null, null, null);
    }

    /** Like {@link #ThingUpdatedEvent(String)} with default values for the remaining parameters. */
    public SSEConnection ThingUpdatedEvent() {
        return ThingUpdatedEvent(null);
    }

    /**
     * Get events for thing status information.
     *
     * @param thingUID: The UID of the thing (default is "*").
     *
     * @return A SSE stream of thing status information events.
     */
    public SSEConnection ThingStatusInfoEvent(String thingUID) {
        if (thingUID == null) {
            thingUID = "*";
        }
        return Py.openStream(this.client, ("openhab/things/" + Py.str(thingUID) + "/status"), null, null, null);
    }

    /** Like {@link #ThingStatusInfoEvent(String)} with default values for the remaining parameters. */
    public SSEConnection ThingStatusInfoEvent() {
        return ThingStatusInfoEvent(null);
    }

    /**
     * Get events for thing status information changes.
     *
     * @param thingUID: The UID of the thing (default is "*").
     *
     * @return A SSE stream of thing status information changed events.
     */
    public SSEConnection ThingStatusInfoChangedEvent(String thingUID) {
        if (thingUID == null) {
            thingUID = "*";
        }
        return Py.openStream(this.client, ("openhab/things/" + Py.str(thingUID) + "/statuschanged"), null, null, null);
    }

    /** Like {@link #ThingStatusInfoChangedEvent(String)} with default values for the remaining parameters. */
    public SSEConnection ThingStatusInfoChangedEvent() {
        return ThingStatusInfoChangedEvent(null);
    }
}
