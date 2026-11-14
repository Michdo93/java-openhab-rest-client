package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;

/**
 * <p>Generated from Things.py of python-openhab-rest-client (tools/py2java.py).
 */
@SuppressWarnings({"unused", "unchecked"})
public class Things {

    private final OpenHABClient client;

    /**
     * Initializes the Things class with an OpenHABClient object.
     *
     * @param client an instance of OpenHABClient that is used for REST-API communication
     */
    public Things(OpenHABClient client) {
        this.client = client;
    }

    /**
     * Get all available things.
     *
     * @param summary: If True, returns only the summary fields.
     * @param staticDataOnly: If True, returns a cacheable list.
     * @param language: The preferred language for the response.
     *
     * @return JSON response with the things.
     */
    public Object getThings(Boolean summary, Boolean staticDataOnly, String language) {
        if (summary == null) {
            summary = false;
        }
        if (staticDataOnly == null) {
            staticDataOnly = false;
        }
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.get("/things", Py.m(headers), Py.m(Py.dict("summary", summary, "staticDataOnly", staticDataOnly)));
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

    /** Like {@link #getThings(Boolean, Boolean, String)} with default values for the remaining parameters. */
    public Object getThings() {
        return getThings(null, null, null);
    }

    /** Like {@link #getThings(Boolean, Boolean, String)} with default values for the remaining parameters. */
    public Object getThings(Boolean summary) {
        return getThings(summary, null, null);
    }

    /** Like {@link #getThings(Boolean, Boolean, String)} with default values for the remaining parameters. */
    public Object getThings(Boolean summary, Boolean staticDataOnly) {
        return getThings(summary, staticDataOnly, null);
    }

    /**
     * Like {@link #getThings(Boolean, Boolean, String)}, the optional parameters given by name,
     * e.g. {@code Map.of("summary", …)}. Allowed: summary, staticDataOnly, language.
     */
    public Object getThings(Map<String, ?> options) {
        Py.checkOptions(options, "getThings", "summary", "staticDataOnly", "language");
        return getThings(Py.opt(options, "summary", Boolean.class), Py.opt(options, "staticDataOnly", Boolean.class), Py.opt(options, "language", String.class));
    }

    /**
     * Creates a new thing and adds it to the registry.
     *
     * @param thingData: The JSON object containing the thing data.
     * @param language: The preferred language for the response.
     *
     * @return The API response.
     */
    public Object createThing(Map<String, Object> thingData, String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Content-Type", "application/json", "Accept", "*/*");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.post("/things", Py.m(headers), Py.dumps(thingData), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 409)) {
                return Py.dict("error", "A thing with the same uid already exists.");
            } else if (Py.eq(status_code, 400)) {
                return Py.dict("error", "A uid must be provided, if no binding can create a thing of this type.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 400)) {
            return Py.dict("error", "A uid must be provided, if no binding can create a thing of this type.");
        } else if (Py.eq(status_code, 409)) {
            return Py.dict("error", "A thing with the same uid already exists.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #createThing(Map, String)} with default values for the remaining parameters. */
    public Object createThing(Map<String, Object> thingData) {
        return createThing(thingData, null);
    }

    /**
     * Gets a thing by UID.
     *
     * @param thingUID: The UID of the thing.
     * @param language: The preferred language for the response.
     *
     * @return JSON response with the thing data.
     */
    public Object getThing(String thingUID, String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.get(("/things/" + Py.str(thingUID)), Py.m(headers), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Thing not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "THing not found.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #getThing(String, String)} with default values for the remaining parameters. */
    public Object getThing(String thingUID) {
        return getThing(thingUID, null);
    }

    /**
     * Updates a thing.
     *
     * @param thingUID: The UID of the thing.
     * @param thingData: The JSON object containing the updated thing data.
     * @param language: The preferred language for the response.
     *
     * @return The API response.
     */
    public Object updateThing(String thingUID, Map<String, Object> thingData, String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Content-Type", "application/json", "Accept", "*/*");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.put(("/things/" + Py.str(thingUID)), Py.m(headers), Py.dumps(thingData), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 409)) {
                return Py.dict("error", "Thing could not be updated as it is not editable.");
            } else if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Thing not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Thing not found.");
        } else if (Py.eq(status_code, 409)) {
            return Py.dict("error", "Thing could not be updated as it is not editable.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #updateThing(String, Map, String)} with default values for the remaining parameters. */
    public Object updateThing(String thingUID, Map<String, Object> thingData) {
        return updateThing(thingUID, thingData, null);
    }

    /**
     * Removes a thing from the registry. Set 'force' to __true__ if you want the thing to be removed immediately.
     *
     * @param thingUID: The UID of the thing.
     * @param force: If True, the thing will be immediately removed.
     * @param language: The preferred language for the response.
     *
     * @return The API response.
     */
    public Object deleteThing(String thingUID, Boolean force, String language) {
        if (force == null) {
            force = false;
        }
        Object response = null, status_code = null;
        try {
            response = this.client.delete(("/things/" + Py.str(thingUID)), Py.m((Py.truthy(language) ? (Object) Py.dict("Accept-Language", language) : (Object) Py.dict())), null, Py.m(Py.dict("force", force)));
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 409)) {
                return Py.dict("error", "Thing could not be deleted because it's not editable.");
            } else if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Thing not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK, was deleted.");
        } else if (Py.eq(status_code, 202)) {
            return Py.dict("message", "ACCEPTED for asynchronous deletion.");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Thing not found.");
        } else if (Py.eq(status_code, 409)) {
            return Py.dict("error", "Thing could not be deleted because it's not editable.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #deleteThing(String, Boolean, String)} with default values for the remaining parameters. */
    public Object deleteThing(String thingUID) {
        return deleteThing(thingUID, null, null);
    }

    /** Like {@link #deleteThing(String, Boolean, String)} with default values for the remaining parameters. */
    public Object deleteThing(String thingUID, Boolean force) {
        return deleteThing(thingUID, force, null);
    }

    /**
     * Like {@link #deleteThing(String, Boolean, String)}, the optional parameters given by name,
     * e.g. {@code Map.of("force", …)}. Allowed: force, language.
     */
    public Object deleteThing(String thingUID, Map<String, ?> options) {
        Py.checkOptions(options, "deleteThing", "force", "language");
        return deleteThing(thingUID, Py.opt(options, "force", Boolean.class), Py.opt(options, "language", String.class));
    }

    /**
     * Updates a thing's configuration.
     *
     * @param thingUID: The UID of the thing.
     * @param configurationData: The configuration data of the thing.
     * @param language: The preferred language for the response.
     *
     * @return The API response.
     */
    public Object updateThingConfiguration(String thingUID, Map<String, Object> configurationData, String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Content-Type", "application/json", "Accept", "*/*");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.put(("/things/" + Py.str(thingUID) + "/config"), Py.m(headers), Py.dumps(configurationData), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 400)) {
                return Py.dict("error", "Configuration of the thing is not valid.");
            } else if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Thing not found.");
            } else if (Py.eq(status_code, 409)) {
                return Py.dict("error", "Thing could not be updated as it is not editable.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 400)) {
            return Py.dict("error", "Configuration of the thing is not valid.");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Thing not found.");
        } else if (Py.eq(status_code, 409)) {
            return Py.dict("error", "Thing could not be updated as it is not editable.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #updateThingConfiguration(String, Map, String)} with default values for the remaining parameters. */
    public Object updateThingConfiguration(String thingUID, Map<String, Object> configurationData) {
        return updateThingConfiguration(thingUID, configurationData, null);
    }

    /**
     * Gets the thing's configuration status.
     *
     * @param thingUID: The UID of the thing.
     * @param language: The preferred language for the response.
     *
     * @return JSON response with the thing's configuration status.
     */
    public Object getThingConfigStatus(String thingUID, String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.get(("/things/" + Py.str(thingUID) + "/config/status"), Py.m(headers), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Thing not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Thing not found.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #getThingConfigStatus(String, String)} with default values for the remaining parameters. */
    public Object getThingConfigStatus(String thingUID) {
        return getThingConfigStatus(thingUID, null);
    }

    /**
     * Sets the thing's enabled status.
     *
     * @param thingUID: The UID of the thing.
     * @param enabled: If True, the thing will be enabled.
     * @param language: The preferred language for the response.
     *
     * @return The API response.
     */
    public Object setThingStatus(String thingUID, Boolean enabled, String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Content-Type", "text/plain", "Accept", "*/*");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.put(("/things/" + Py.str(thingUID) + "/enable"), Py.m(headers), (Py.truthy(enabled) ? (Object) "true" : (Object) "false"), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Thing not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Thing not found.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #setThingStatus(String, Boolean, String)} with default values for the remaining parameters. */
    public Object setThingStatus(String thingUID, Boolean enabled) {
        return setThingStatus(thingUID, enabled, null);
    }

    public Object enableThing(String thingUID) {
        return this.setThingStatus(thingUID, true, null);
    }

    public Object disableThing(String thingUID) {
        return this.setThingStatus(thingUID, false, null);
    }

    /**
     * Updates the firmware of a thing.
     *
     * @param thingUID: The UID of the thing.
     * @param firmwareVersion: The firmware version.
     * @param language: The preferred language for the response.
     *
     * @return The API response.
     */
    public Object updateThingFirmware(String thingUID, String firmwareVersion, String language) {
        Object response = null, status_code = null;
        try {
            response = this.client.put(("/things/" + Py.str(thingUID) + "/firmware/" + Py.str(firmwareVersion)), Py.m((Py.truthy(language) ? (Object) Py.dict("Accept-Language", language) : (Object) Py.dict())), null, null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 400)) {
                return Py.dict("error", "Firmware update preconditions not satisfied.");
            } else if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Thing not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Thing not found.");
        } else if (Py.eq(status_code, 400)) {
            return Py.dict("error", "Firmware update preconditions not satisfied.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #updateThingFirmware(String, String, String)} with default values for the remaining parameters. */
    public Object updateThingFirmware(String thingUID, String firmwareVersion) {
        return updateThingFirmware(thingUID, firmwareVersion, null);
    }

    /**
     * Gets the thing's firmware status.
     *
     * @param thingUID: The UID of the thing.
     * @param language: The preferred language for the response.
     *
     * @return JSON response with the firmware status.
     */
    public Object getThingFirmwareStatus(String thingUID, String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Accept", "*/*");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.get(("/things/" + Py.str(thingUID) + "/firmware/status"), Py.m(headers), null);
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
        } else if (Py.eq(status_code, 204)) {
            return Py.dict("error", "No firmware status provided by this Thing.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #getThingFirmwareStatus(String, String)} with default values for the remaining parameters. */
    public Object getThingFirmwareStatus(String thingUID) {
        return getThingFirmwareStatus(thingUID, null);
    }

    /**
     * Gets all available firmwares for the provided thing UID.
     *
     * @param thingUID: The UID of the thing.
     * @param language: The preferred language for the response.
     *
     * @return A list of available firmwares.
     */
    public Object getThingFirmwares(String thingUID, String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.get(("/things/" + Py.str(thingUID) + "/firmwares"), Py.m(headers), null);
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
        } else if (Py.eq(status_code, 204)) {
            return Py.dict("error", "No firmwares found.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #getThingFirmwares(String, String)} with default values for the remaining parameters. */
    public Object getThingFirmwares(String thingUID) {
        return getThingFirmwares(thingUID, null);
    }

    /**
     * Gets the thing's status.
     *
     * @param thingUID: The UID of the thing.
     * @param language: The preferred language for the response.
     *
     * @return JSON response with the thing's status.
     */
    public Object getThingStatus(String thingUID, String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.get(("/things/" + Py.str(thingUID) + "/status"), Py.m(headers), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Thing not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Thing not found.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #getThingStatus(String, String)} with default values for the remaining parameters. */
    public Object getThingStatus(String thingUID) {
        return getThingStatus(thingUID, null);
    }
}
