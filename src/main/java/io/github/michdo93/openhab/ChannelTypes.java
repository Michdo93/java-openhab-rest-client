package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;

/**
 * <p>Generated from ChannelTypes.py of python-openhab-rest-client (tools/py2java.py).
 */
@SuppressWarnings({"unused", "unchecked"})
public class ChannelTypes {

    private final OpenHABClient client;

    /**
     * Initializes the ChannelTypes class with an OpenHABClient object.
     *
     * @param client an instance of OpenHABClient that is used for REST-API communication
     */
    public ChannelTypes(OpenHABClient client) {
        this.client = client;
    }

    /**
     * Retrieves all available channel types.
     *
     * @param language: Optional headers 'Accept-Language' to specify the preferred language.
     * @param prefixes: Optional query parameter to filter channel types by prefix.
     *
     * @return A list of channel types.
     */
    public Object getChannelTypes(String prefixes, String language) {
        Object headers = null, params = null, response = null, status_code = null;
        headers = Py.dict("Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        params = Py.dict();
        if (Py.truthy(prefixes)) {
            Py.set(params, "prefixes", prefixes);
        }
        try {
            response = this.client.get("/channel-types", Py.m(headers), Py.m(params));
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

    /** Like {@link #getChannelTypes(String, String)} with default values for the remaining parameters. */
    public Object getChannelTypes() {
        return getChannelTypes(null, null);
    }

    /** Like {@link #getChannelTypes(String, String)} with default values for the remaining parameters. */
    public Object getChannelTypes(String prefixes) {
        return getChannelTypes(prefixes, null);
    }

    /**
     * Like {@link #getChannelTypes(String, String)}, the optional parameters given by name,
     * e.g. {@code Map.of("prefixes", …)}. Allowed: prefixes, language.
     */
    public Object getChannelTypes(Map<String, ?> options) {
        Py.checkOptions(options, "getChannelTypes", "prefixes", "language");
        return getChannelTypes(Py.opt(options, "prefixes", String.class), Py.opt(options, "language", String.class));
    }

    /**
     * Retrieves the item types the given trigger channel type UID can be linked to.
     *
     * @param channelTypeUID: The unique UID of the channel type.
     * @param language: Optional headers 'Accept-Language' to specify the preferred language.
     *
     * @return Details of the specific channel type.
     */
    public Object getChannelType(String channelTypeUID, String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.get(("/channel-types/" + Py.str(channelTypeUID)), Py.m(headers), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Channel type with provided channelTypeUID does not exist.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Channel type with provided channelTypeUID does not exist.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #getChannelType(String, String)} with default values for the remaining parameters. */
    public Object getChannelType(String channelTypeUID) {
        return getChannelType(channelTypeUID, null);
    }

    /**
     * Retrieves the item types that can be linked to the specified trigger channel type.
     *
     * @param channelTypeUID: The unique UID of the channel type.
     *
     * @return A list of item types.
     */
    public Object getLinkableItemTypes(String channelTypeUID) {
        Object response = null, status_code = null;
        try {
            response = this.client.get(("/channel-types/" + Py.str(channelTypeUID) + "/linkableItemTypes"), Py.m(Py.dict("Accept", "application/json")), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 204)) {
                return Py.dict("error", "No content: channel type has no linkable items or is no trigger channel.");
            } else if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Given channel type UID not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Given channel type UID not found.");
        } else if (Py.eq(status_code, 204)) {
            return Py.dict("error", "No content: channel type has no linkable items or is no trigger channel.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }
}
