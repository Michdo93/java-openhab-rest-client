package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;

/**
 * <p>Generated from ModuleTypes.py of python-openhab-rest-client (tools/py2java.py).
 */
@SuppressWarnings({"unused", "unchecked"})
public class ModuleTypes {

    private final OpenHABClient client;

    /**
     * Initializes the ModuleTypes class with an OpenHABClient object.
     *
     * @param client an instance of OpenHABClient that is used for REST-API communication
     */
    public ModuleTypes(OpenHABClient client) {
        this.client = client;
    }

    /**
     * Get all available module types.
     *
     * @param tags: Optional filter for tags.
     * @param typeFilter: Optional filter for the type (action, condition, trigger).
     * @param language: (Optional) Language setting for the Accept-Language header.
     *
     * @return A list of module types.
     */
    public Object getModuleTypes(Object tags, String typeFilter, String language) {
        Object headers = null, params = null, response = null, status_code = null;
        headers = Py.dict("Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        params = Py.dict();
        if (Py.truthy(tags)) {
            Py.set(params, "tags", tags);
        }
        if (Py.truthy(typeFilter)) {
            Py.set(params, "type", typeFilter);
        }
        try {
            response = this.client.get("/module-types", Py.m(headers), Py.m(params));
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

    /** Like {@link #getModuleTypes(Object, String, String)} with default values for the remaining parameters. */
    public Object getModuleTypes() {
        return getModuleTypes(null, null, null);
    }

    /** Like {@link #getModuleTypes(Object, String, String)} with default values for the remaining parameters. */
    public Object getModuleTypes(Object tags) {
        return getModuleTypes(tags, null, null);
    }

    /** Like {@link #getModuleTypes(Object, String, String)} with default values for the remaining parameters. */
    public Object getModuleTypes(Object tags, String typeFilter) {
        return getModuleTypes(tags, typeFilter, null);
    }

    /**
     * Gets a module type corresponding to the given UID.
     *
     * @param moduleTypeUID: The UID of the module type.
     * @param language: (Optional) Language setting for the Accept-Language header.
     *
     * @return A dictionary with the module type information.
     */
    public Object getModuleType(String moduleTypeUID, String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.get(("/module-types/" + Py.str(moduleTypeUID)), Py.m(headers), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Module Type corresponding to the given UID was not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Module Type corresponding to the given UID was not found.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #getModuleType(String, String)} with default values for the remaining parameters. */
    public Object getModuleType(String moduleTypeUID) {
        return getModuleType(moduleTypeUID, null);
    }
}
