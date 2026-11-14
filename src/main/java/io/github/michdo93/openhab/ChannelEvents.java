package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;

/**
 * <p>Generated from Events.py of python-openhab-rest-client (tools/py2java.py).
 */
@SuppressWarnings({"unused", "unchecked"})
public class ChannelEvents {

    private final OpenHABClient client;

    /**
     * Initializes the ChannelEvents class with an OpenHABClient object.
     *
     * @param client an instance of OpenHABClient that is used for REST-API communication
     */
    public ChannelEvents(OpenHABClient client) {
        this.client = client;
    }

    /**
     * Get events for changes in channel descriptions.
     *
     * @param channelUID: The UID of the channel (default is "*").
     *
     * @return A SSE stream of channel description changed events.
     */
    public SSEConnection ChannelDescriptionChangedEvent(String channelUID) {
        if (channelUID == null) {
            channelUID = "*";
        }
        return Py.openStream(this.client, ("openhab/channels/" + Py.str(channelUID) + "/descriptionchanged"), null, null, null);
    }

    /** Like {@link #ChannelDescriptionChangedEvent(String)} with default values for the remaining parameters. */
    public SSEConnection ChannelDescriptionChangedEvent() {
        return ChannelDescriptionChangedEvent(null);
    }

    /**
     * Get events for triggered channels.
     *
     * @param channelUID: The UID of the channel (default is "*").
     *
     * @return A SSE stream of channel triggered events.
     */
    public SSEConnection ChannelTriggeredEvent(String channelUID) {
        if (channelUID == null) {
            channelUID = "*";
        }
        return Py.openStream(this.client, ("openhab/channels/" + Py.str(channelUID) + "/triggered"), null, null, null);
    }

    /** Like {@link #ChannelTriggeredEvent(String)} with default values for the remaining parameters. */
    public SSEConnection ChannelTriggeredEvent() {
        return ChannelTriggeredEvent(null);
    }
}
