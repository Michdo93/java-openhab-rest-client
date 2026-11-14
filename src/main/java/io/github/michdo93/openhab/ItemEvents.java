package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;

/**
 * <p>Generated from Events.py of python-openhab-rest-client (tools/py2java.py).
 */
@SuppressWarnings({"unused", "unchecked"})
public class ItemEvents {

    private final OpenHABClient client;

    /**
     * Initializes the ItemEvents class with an OpenHABClient object.
     *
     * @param client an instance of OpenHABClient that is used for REST-API communication
     */
    public ItemEvents(OpenHABClient client) {
        this.client = client;
    }

    /**
     * Get all item-related events.
     *
     * @return A SSE stream of item events.
     */
    public SSEConnection ItemEvent() {
        return Py.openStream(this.client, "openhab/items/*", null, null, null);
    }

    /**
     * Get events for added items.
     *
     * @param itemName: The name of the item (default is "*").
     *
     * @return A SSE stream of added item events.
     */
    public SSEConnection ItemAddedEvent(String itemName) {
        if (itemName == null) {
            itemName = "*";
        }
        return Py.openStream(this.client, ("openhab/items/" + Py.str(itemName) + "/added"), null, null, null);
    }

    /** Like {@link #ItemAddedEvent(String)} with default values for the remaining parameters. */
    public SSEConnection ItemAddedEvent() {
        return ItemAddedEvent(null);
    }

    /**
     * Get events for removed items.
     *
     * @param itemName: The name of the item (default is "*").
     *
     * @return A SSE stream of removed item events.
     */
    public SSEConnection ItemRemovedEvent(String itemName) {
        if (itemName == null) {
            itemName = "*";
        }
        return Py.openStream(this.client, ("openhab/items/" + Py.str(itemName) + "/removed"), null, null, null);
    }

    /** Like {@link #ItemRemovedEvent(String)} with default values for the remaining parameters. */
    public SSEConnection ItemRemovedEvent() {
        return ItemRemovedEvent(null);
    }

    /**
     * Get events for updated items.
     *
     * @param itemName: The name of the item (default is "*").
     *
     * @return A SSE stream of updated item events.
     */
    public SSEConnection ItemUpdatedEvent(String itemName) {
        if (itemName == null) {
            itemName = "*";
        }
        return Py.openStream(this.client, ("openhab/items/" + Py.str(itemName) + "/updated"), null, null, null);
    }

    /** Like {@link #ItemUpdatedEvent(String)} with default values for the remaining parameters. */
    public SSEConnection ItemUpdatedEvent() {
        return ItemUpdatedEvent(null);
    }

    /**
     * Get events for item commands.
     *
     * @param itemName: The name of the item (default is "*").
     *
     * @return A SSE stream of item command events.
     */
    public SSEConnection ItemCommandEvent(String itemName) {
        if (itemName == null) {
            itemName = "*";
        }
        return Py.openStream(this.client, ("openhab/items/" + Py.str(itemName) + "/command"), null, null, null);
    }

    /** Like {@link #ItemCommandEvent(String)} with default values for the remaining parameters. */
    public SSEConnection ItemCommandEvent() {
        return ItemCommandEvent(null);
    }

    /**
     * Get events for item state updates.
     *
     * @param itemName: The name of the item (default is "*").
     *
     * @return A SSE stream of item state events.
     */
    public SSEConnection ItemStateEvent(String itemName) {
        if (itemName == null) {
            itemName = "*";
        }
        return Py.openStream(this.client, ("openhab/items/" + Py.str(itemName) + "/state"), null, null, null);
    }

    /** Like {@link #ItemStateEvent(String)} with default values for the remaining parameters. */
    public SSEConnection ItemStateEvent() {
        return ItemStateEvent(null);
    }

    /**
     * Get events for predicted item state changes.
     *
     * @param itemName: The name of the item (default is "*").
     *
     * @return A SSE stream of item state predicted events.
     */
    public SSEConnection ItemStatePredictedEvent(String itemName) {
        if (itemName == null) {
            itemName = "*";
        }
        return Py.openStream(this.client, ("openhab/items/" + Py.str(itemName) + "/statepredicted"), null, null, null);
    }

    /** Like {@link #ItemStatePredictedEvent(String)} with default values for the remaining parameters. */
    public SSEConnection ItemStatePredictedEvent() {
        return ItemStatePredictedEvent(null);
    }

    /**
     * Get events for item state changes.
     *
     * Note: with the default "*", state changes of group items are included as
     * well, because their topic openhab/items/&lt;group&gt;/&lt;member&gt;/statechanged also
     * matches the pattern.
     *
     * @param itemName: The name of the item (default is "*").
     *
     * @return A SSE stream of item state changed events.
     */
    public SSEConnection ItemStateChangedEvent(String itemName) {
        if (itemName == null) {
            itemName = "*";
        }
        return Py.openStream(this.client, ("openhab/items/" + Py.str(itemName) + "/statechanged"), null, null, null);
    }

    /** Like {@link #ItemStateChangedEvent(String)} with default values for the remaining parameters. */
    public SSEConnection ItemStateChangedEvent() {
        return ItemStateChangedEvent(null);
    }

    /**
     * Get events for state changes of group items.
     *
     * @param itemName: The name of the group item (default is "*").
     * @param memberName: The name of the group member that caused the change (default is "*").
     *
     * @return A SSE stream of group item state changed events.
     */
    public SSEConnection GroupItemStateChangedEvent(String itemName, String memberName) {
        if (itemName == null) {
            itemName = "*";
        }
        if (memberName == null) {
            memberName = "*";
        }
        return Py.openStream(this.client, ("openhab/items/" + Py.str(itemName) + "/" + Py.str(memberName) + "/statechanged"), null, null, null);
    }

    /** Like {@link #GroupItemStateChangedEvent(String, String)} with default values for the remaining parameters. */
    public SSEConnection GroupItemStateChangedEvent() {
        return GroupItemStateChangedEvent(null, null);
    }

    /** Like {@link #GroupItemStateChangedEvent(String, String)} with default values for the remaining parameters. */
    public SSEConnection GroupItemStateChangedEvent(String itemName) {
        return GroupItemStateChangedEvent(itemName, null);
    }

    /**
     * Like {@link #GroupItemStateChangedEvent(String, String)}, the optional parameters given by name,
     * e.g. {@code Map.of("itemName", …)}. Allowed: itemName, memberName.
     */
    public SSEConnection GroupItemStateChangedEvent(Map<String, ?> options) {
        Py.checkOptions(options, "GroupItemStateChangedEvent", "itemName", "memberName");
        return GroupItemStateChangedEvent(Py.opt(options, "itemName", String.class), Py.opt(options, "memberName", String.class));
    }
}
