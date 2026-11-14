package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;

/**
 * <p>Generated from ThingTypes.py of python-openhab-rest-client (tools/py2java.py).
 */
@SuppressWarnings({"unused", "unchecked"})
public class ThingTypes {

    private final OpenHABClient client;

    /**
     * Initializes the ThingTypes class with an OpenHABClient object.
     *
     * @param client an instance of OpenHABClient that is used for REST-API communication
     */
    public ThingTypes(OpenHABClient client) {
        this.client = client;
    }

    /**
     * Gets all available thing types without config description, channels, and properties.
     *
     * @param bindingID: (Optional) Filter by binding ID.
     * @param language: (Optional) Language setting for the Accept-Language header.
     *
     * @return A list of thing types.
     */
    public Object getThingTypes(String bindingID, String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.get("/thing-types", Py.m(headers), Py.m((Py.truthy(bindingID) ? (Object) Py.dict("bindingId", bindingID) : (Object) Py.dict())));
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

    /** Like {@link #getThingTypes(String, String)} with default values for the remaining parameters. */
    public Object getThingTypes() {
        return getThingTypes(null, null);
    }

    /** Like {@link #getThingTypes(String, String)} with default values for the remaining parameters. */
    public Object getThingTypes(String bindingID) {
        return getThingTypes(bindingID, null);
    }

    /**
     * Like {@link #getThingTypes(String, String)}, the optional parameters given by name,
     * e.g. {@code Map.of("bindingID", …)}. Allowed: bindingID, language.
     */
    public Object getThingTypes(Map<String, ?> options) {
        Py.checkOptions(options, "getThingTypes", "bindingID", "language");
        return getThingTypes(Py.opt(options, "bindingID", String.class), Py.opt(options, "language", String.class));
    }

    /**
     * Gets a thing type by UID.
     *
     * @param thingTypeUID: The UID of the thing type.
     * @param language: (Optional) Language setting for the Accept-Language header.
     *
     * @return A dictionary with the details of the thing type or an empty response with status 204.
     */
    public Object getThingType(String thingTypeUID, String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.get(("/thing-types/" + Py.str(thingTypeUID)), Py.m(headers), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "No Content.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "No Content.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #getThingType(String, String)} with default values for the remaining parameters. */
    public Object getThingType(String thingTypeUID) {
        return getThingType(thingTypeUID, null);
    }
}
