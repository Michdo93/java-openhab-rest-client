package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;

/**
 * <p>Generated from Services.py of python-openhab-rest-client (tools/py2java.py).
 */
@SuppressWarnings({"unused", "unchecked"})
public class Services {

    private final OpenHABClient client;

    /**
     * Initializes the Services class with an OpenHABClient object.
     *
     * @param client an instance of OpenHABClient that is used for REST-API communication
     */
    public Services(OpenHABClient client) {
        this.client = client;
    }

    /**
     * Get all configurable services.
     *
     * @param language: Optional language setting (as header).
     *
     * @return A list of services (JSON).
     */
    public Object getServices(String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.get("/services", Py.m(headers), null);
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

    /** Like {@link #getServices(String)} with default values for the remaining parameters. */
    public Object getServices() {
        return getServices(null);
    }

    /**
     * Get configurable service for the given service ID.
     *
     * @param serviceID: The ID of the service to retrieve.
     * @param language: Optional language setting (as header).
     *
     * @return The service object (JSON).
     */
    public Object getService(String serviceID, String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.get(("/services/" + Py.str(serviceID)), Py.m(headers), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Not found.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #getService(String, String)} with default values for the remaining parameters. */
    public Object getService(String serviceID) {
        return getService(serviceID, null);
    }

    /**
     * Get service configuration for the given service ID.
     *
     * @param serviceID: The ID of the service.
     *
     * @return The configuration of the service (JSON).
     */
    public Object getServiceConfig(String serviceID) {
        Object response = null, status_code = null;
        try {
            response = this.client.get(("/services/" + Py.str(serviceID) + "/config"), Py.m(Py.dict("Accept", "application/json")), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 500)) {
                return Py.dict("error", "Configuration can not be read due to internal error.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 500)) {
            return Py.dict("error", "Configuration can not be read due to internal error.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Updates a service configuration for the given service ID and returns the old configuration.
     *
     * @param serviceID: The ID of the service.
     * @param configData: The new configuration data (as a dictionary).
     *
     * @return The old configuration of the service (JSON).
     */
    public Object updateServiceConfig(String serviceID, Map<String, Object> configData, String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Content-Type", "application/json", "Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.put(("/services/" + Py.str(serviceID) + "/config"), Py.m(headers), Py.dumps(configData), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 500)) {
                return Py.dict("error", "Configuration can not be updated due to internal error.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 204)) {
            return Py.dict("message", "OK, no old configuration.");
        } else if (Py.eq(status_code, 500)) {
            return Py.dict("error", "Configuration can not be updated due to internal error.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #updateServiceConfig(String, Map, String)} with default values for the remaining parameters. */
    public Object updateServiceConfig(String serviceID, Map<String, Object> configData) {
        return updateServiceConfig(serviceID, configData, null);
    }

    /**
     * Deletes a service configuration for the given service ID and returns the old configuration.
     *
     * @param serviceID: The ID of the service.
     *
     * @return The old configuration of the service (JSON).
     */
    public Object deleteServiceConfig(String serviceID) {
        Object response = null, status_code = null;
        try {
            response = this.client.delete(("/services/" + Py.str(serviceID) + "/config"), Py.m(Py.dict("Accept", "application/json")), null, null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 500)) {
                return Py.dict("error", "Configuration can not be updated due to internal error.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 204)) {
            return Py.dict("message", "OK, no old configuration.");
        } else if (Py.eq(status_code, 500)) {
            return Py.dict("error", "Configuration can not be updated due to internal error.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Get existing multiple context service configurations for the given factory PID.
     *
     * @param serviceID: The ID of the service.
     * @param language: Optional language setting (as header).
     *
     * @return A list of contexts (JSON).
     */
    public Object getServiceContexts(String serviceID, String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.get(("/services/" + Py.str(serviceID) + "/contexts"), Py.m(headers), null);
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

    /** Like {@link #getServiceContexts(String, String)} with default values for the remaining parameters. */
    public Object getServiceContexts(String serviceID) {
        return getServiceContexts(serviceID, null);
    }
}
