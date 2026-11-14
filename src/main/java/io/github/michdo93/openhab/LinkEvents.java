package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;

/**
 * <p>Generated from Events.py of python-openhab-rest-client (tools/py2java.py).
 */
@SuppressWarnings({"unused", "unchecked"})
public class LinkEvents {

    private final OpenHABClient client;

    /**
     * Initializes the LinkEvents class with an OpenHABClient object.
     *
     * @param client an instance of OpenHABClient that is used for REST-API communication
     */
    public LinkEvents(OpenHABClient client) {
        this.client = client;
    }

    /**
     * Get events for added item-channel links.
     *
     * @param itemName: The name of the item (default is "*").
     * @param channelUID: The UID of the channel (default is "*").
     *
     * @return A SSE stream of added item-channel link events.
     */
    public SSEConnection ItemChannelLinkAddedEvent(String itemName, String channelUID) {
        if (itemName == null) {
            itemName = "*";
        }
        if (channelUID == null) {
            channelUID = "*";
        }
        return Py.openStream(this.client, ("openhab/links/" + Py.str(itemName) + "-" + Py.str(channelUID) + "/added"), null, null, null);
    }

    /** Like {@link #ItemChannelLinkAddedEvent(String, String)} with default values for the remaining parameters. */
    public SSEConnection ItemChannelLinkAddedEvent() {
        return ItemChannelLinkAddedEvent(null, null);
    }

    /** Like {@link #ItemChannelLinkAddedEvent(String, String)} with default values for the remaining parameters. */
    public SSEConnection ItemChannelLinkAddedEvent(String itemName) {
        return ItemChannelLinkAddedEvent(itemName, null);
    }

    /**
     * Like {@link #ItemChannelLinkAddedEvent(String, String)}, the optional parameters given by name,
     * e.g. {@code Map.of("itemName", …)}. Allowed: itemName, channelUID.
     */
    public SSEConnection ItemChannelLinkAddedEvent(Map<String, ?> options) {
        Py.checkOptions(options, "ItemChannelLinkAddedEvent", "itemName", "channelUID");
        return ItemChannelLinkAddedEvent(Py.opt(options, "itemName", String.class), Py.opt(options, "channelUID", String.class));
    }

    /**
     * Get events for removed item-channel links.
     *
     * @param itemName: The name of the item (default is "*").
     * @param channelUID: The UID of the channel (default is "*").
     *
     * @return A SSE stream of removed item-channel link events.
     */
    public SSEConnection ItemChannelLinkRemovedEvent(String itemName, String channelUID) {
        if (itemName == null) {
            itemName = "*";
        }
        if (channelUID == null) {
            channelUID = "*";
        }
        return Py.openStream(this.client, ("openhab/links/" + Py.str(itemName) + "-" + Py.str(channelUID) + "/removed"), null, null, null);
    }

    /** Like {@link #ItemChannelLinkRemovedEvent(String, String)} with default values for the remaining parameters. */
    public SSEConnection ItemChannelLinkRemovedEvent() {
        return ItemChannelLinkRemovedEvent(null, null);
    }

    /** Like {@link #ItemChannelLinkRemovedEvent(String, String)} with default values for the remaining parameters. */
    public SSEConnection ItemChannelLinkRemovedEvent(String itemName) {
        return ItemChannelLinkRemovedEvent(itemName, null);
    }

    /**
     * Like {@link #ItemChannelLinkRemovedEvent(String, String)}, the optional parameters given by name,
     * e.g. {@code Map.of("itemName", …)}. Allowed: itemName, channelUID.
     */
    public SSEConnection ItemChannelLinkRemovedEvent(Map<String, ?> options) {
        Py.checkOptions(options, "ItemChannelLinkRemovedEvent", "itemName", "channelUID");
        return ItemChannelLinkRemovedEvent(Py.opt(options, "itemName", String.class), Py.opt(options, "channelUID", String.class));
    }
}
