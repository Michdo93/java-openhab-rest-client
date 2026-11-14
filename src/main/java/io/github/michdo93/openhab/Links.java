package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;

/**
 * <p>Generated from Links.py of python-openhab-rest-client (tools/py2java.py).
 */
@SuppressWarnings({"unused", "unchecked"})
public class Links {

    private final OpenHABClient client;

    /**
     * Initializes the Links class with an OpenHABClient object.
     *
     * @param client an instance of OpenHABClient that is used for REST-API communication
     */
    public Links(OpenHABClient client) {
        this.client = client;
    }

    /**
     * Gets all available links.
     *
     * @param channelUID: Optional; Filters by the Channel UID.
     * @param itemName: Optional; Filters by the Item Name.
     *
     * @return A list of links containing details such as ItemName, ChannelUID, and configuration.
     */
    public Object getLinks(String channelUID, String itemName) {
        Object params = null, response = null, status_code = null;
        params = Py.dict();
        if (Py.truthy(channelUID)) {
            Py.set(params, "channelUID", channelUID);
        }
        if (Py.truthy(itemName)) {
            Py.set(params, "itemName", itemName);
        }
        try {
            response = this.client.get("/links", Py.m(Py.dict("Accept", "application/json")), Py.m(params));
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (!Py.eq(status_code, 200)) {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #getLinks(String, String)} with default values for the remaining parameters. */
    public Object getLinks() {
        return getLinks(null, null);
    }

    /** Like {@link #getLinks(String, String)} with default values for the remaining parameters. */
    public Object getLinks(String channelUID) {
        return getLinks(channelUID, null);
    }

    /**
     * Like {@link #getLinks(String, String)}, the optional parameters given by name,
     * e.g. {@code Map.of("channelUID", …)}. Allowed: channelUID, itemName.
     */
    public Object getLinks(Map<String, ?> options) {
        Py.checkOptions(options, "getLinks", "channelUID", "itemName");
        return getLinks(Py.opt(options, "channelUID", String.class), Py.opt(options, "itemName", String.class));
    }

    /**
     * Retrieves an individual link.
     *
     * @param itemName: The name of the item.
     * @param channelUID: The UID of the channel.
     *
     * @return The link with details of the item, channel UID, and configuration.
     */
    public Object getLink(String itemName, String channelUID) {
        Object channelPath = null, itemPath = null, response = null, status_code = null;
        itemPath = Py.quoteAll(itemName);
        channelPath = Py.quoteAll(channelUID);
        try {
            response = this.client.get(("/links/" + Py.str(itemPath) + "/" + Py.str(channelPath)), Py.m(Py.dict("Accept", "application/json")), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Link not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Link not found.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Links an item to a channel.
     *
     * @param itemName: The name of the item.
     * @param channelUID: The UID of the channel.
     * @param configuration: The configuration for the link.
     *
     * @return The API response when the link is successfully created.
     */
    public Object linkItemToChannel(String itemName, String channelUID, Map<String, Object> configuration) {
        Object channelPath = null, itemPath = null, response = null, status_code = null;
        itemPath = Py.quoteAll(itemName);
        channelPath = Py.quoteAll(channelUID);
        try {
            response = this.client.put(("/links/" + Py.str(itemPath) + "/" + Py.str(channelPath)), Py.m(Py.dict("Content-Type", "application/json")), Py.dumps(Py.dict("itemName", itemName, "channelUID", channelUID, "configuration", configuration)), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 405)) {
                return Py.dict("error", "Link is not editable.");
            } else if (Py.eq(status_code, 400)) {
                return Py.dict("error", "Content does not match the path.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 400)) {
            return Py.dict("error", "Content does not match the path.");
        } else if (Py.eq(status_code, 405)) {
            return Py.dict("error", "Link is not editable.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Unlinks an item from a channel.
     *
     * @param itemName: The name of the item.
     * @param channelUID: The UID of the channel.
     *
     * @return The API response when the link is successfully removed.
     */
    public Object unlinkItemFromChannel(String itemName, String channelUID) {
        Object channelPath = null, itemPath = null, response = null, status_code = null;
        itemPath = Py.quoteAll(itemName);
        channelPath = Py.quoteAll(channelUID);
        try {
            response = this.client.delete(("/links/" + Py.str(itemPath) + "/" + Py.str(channelPath)), Py.m(Py.dict("Content-Type", "application/json")), null, null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 405)) {
                return Py.dict("error", "Link not editable.");
            } else if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Link not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Link not found.");
        } else if (Py.eq(status_code, 405)) {
            return Py.dict("error", "Link not editable.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Delete all links that refer to an item or thing.
     *
     * @param object: The name of the item or the UID of the thing.
     *
     * @return The API response when all links are successfully deleted.
     */
    public Object deleteAllLinks(String object) {
        Object response = null, status_code = null;
        try {
            response = this.client.delete(("/links/" + Py.str(object)), Py.m(Py.dict("Accept", "application/json")), null, null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (!Py.eq(status_code, 200)) {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Get orphan links between items and broken/non-existent thing channels.
     *
     * @return A list of orphan links.
     */
    public Object getOrphanLinks() {
        Object response = null, status_code = null;
        try {
            response = this.client.get("/links/orphans", Py.m(Py.dict("Accept", "application/json")), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (!Py.eq(status_code, 200)) {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Remove unused/orphaned links.
     *
     * @return The API response when the links are successfully removed.
     */
    public Object purgeUnusedLinks() {
        Object response = null, status_code = null;
        try {
            response = this.client.post("/links/purge", null, null, null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (!Py.eq(status_code, 200)) {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }
}
