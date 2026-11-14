package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;

/**
 * <p>Generated from ProfileTypes.py of python-openhab-rest-client (tools/py2java.py).
 */
@SuppressWarnings({"unused", "unchecked"})
public class ProfileTypes {

    private final OpenHABClient client;

    /**
     * Initializes the ProfileTypes class with an OpenHABClient object.
     *
     * @param client an instance of OpenHABClient that is used for REST-API communication
     */
    public ProfileTypes(OpenHABClient client) {
        this.client = client;
    }

    /**
     * Gets all available profile types.
     *
     * @param channelTypeUID: Optional filter for the channel type.
     * @param itemType: Optional filter for the item type.
     * @param language: (Optional) Language setting for the Accept-Language header.
     *
     * @return A list of profile types.
     */
    public Object getProfileTypes(String channelTypeUID, String itemType, String language) {
        Object headers = null, params = null, response = null, status_code = null;
        headers = Py.dict("Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        params = Py.dict();
        if (Py.truthy(channelTypeUID)) {
            Py.set(params, "channelTypeUID", channelTypeUID);
        }
        if (Py.truthy(itemType)) {
            Py.set(params, "itemType", itemType);
        }
        try {
            response = this.client.get("/profile-types", Py.m(headers), Py.m(params));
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

    /** Like {@link #getProfileTypes(String, String, String)} with default values for the remaining parameters. */
    public Object getProfileTypes() {
        return getProfileTypes(null, null, null);
    }

    /** Like {@link #getProfileTypes(String, String, String)} with default values for the remaining parameters. */
    public Object getProfileTypes(String channelTypeUID) {
        return getProfileTypes(channelTypeUID, null, null);
    }

    /** Like {@link #getProfileTypes(String, String, String)} with default values for the remaining parameters. */
    public Object getProfileTypes(String channelTypeUID, String itemType) {
        return getProfileTypes(channelTypeUID, itemType, null);
    }

    /**
     * Like {@link #getProfileTypes(String, String, String)}, the optional parameters given by name,
     * e.g. {@code Map.of("channelTypeUID", …)}. Allowed: channelTypeUID, itemType, language.
     */
    public Object getProfileTypes(Map<String, ?> options) {
        Py.checkOptions(options, "getProfileTypes", "channelTypeUID", "itemType", "language");
        return getProfileTypes(Py.opt(options, "channelTypeUID", String.class), Py.opt(options, "itemType", String.class), Py.opt(options, "language", String.class));
    }
}
