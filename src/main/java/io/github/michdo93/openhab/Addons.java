package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;

/**
 * <p>Generated from Addons.py of python-openhab-rest-client (tools/py2java.py).
 */
@SuppressWarnings({"unused", "unchecked"})
public class Addons {

    private final OpenHABClient client;

    /**
     * Initializes the Addons class with an OpenHABClient object.
     *
     * @param client an instance of OpenHABClient that is used for REST-API communication
     */
    public Addons(OpenHABClient client) {
        this.client = client;
    }

    /**
     * Retrieves a list of all available add-ons.
     *
     * @param serviceID: Optional service ID to filter the results.
     * @param language: Optional language preference for the response.
     *
     * @return A dictionary containing the add-ons data.
     */
    public Object getAddons(String serviceID, String language) {
        Object headers = null, params = null, response = null, status_code = null;
        params = (Py.truthy(serviceID) ? (Object) Py.dict("serviceId", serviceID) : (Object) Py.dict());
        headers = Py.dict("Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.get("/addons", Py.m(headers), Py.m(params));
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Service not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Service not found.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #getAddons(String, String)} with default values for the remaining parameters. */
    public Object getAddons() {
        return getAddons(null, null);
    }

    /** Like {@link #getAddons(String, String)} with default values for the remaining parameters. */
    public Object getAddons(String serviceID) {
        return getAddons(serviceID, null);
    }

    /**
     * Like {@link #getAddons(String, String)}, the optional parameters given by name,
     * e.g. {@code Map.of("serviceID", …)}. Allowed: serviceID, language.
     */
    public Object getAddons(Map<String, ?> options) {
        Py.checkOptions(options, "getAddons", "serviceID", "language");
        return getAddons(Py.opt(options, "serviceID", String.class), Py.opt(options, "language", String.class));
    }

    /**
     * Retrieves details of a specific add-on by its ID.
     *
     * @param addonID: The unique identifier of the add-on.
     * @param serviceID: Optional service ID to filter the results.
     * @param language: Optional language preference for the response.
     *
     * @return A dictionary containing details of the specified add-on.
     */
    public Object getAddon(String addonID, String serviceID, String language) {
        Object headers = null, params = null, response = null, status_code = null;
        params = (Py.truthy(serviceID) ? (Object) Py.dict("serviceId", serviceID) : (Object) Py.dict());
        headers = Py.dict("Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.get(("/addons/" + Py.str(addonID)), Py.m(headers), Py.m(params));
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

    /** Like {@link #getAddon(String, String, String)} with default values for the remaining parameters. */
    public Object getAddon(String addonID) {
        return getAddon(addonID, null, null);
    }

    /** Like {@link #getAddon(String, String, String)} with default values for the remaining parameters. */
    public Object getAddon(String addonID, String serviceID) {
        return getAddon(addonID, serviceID, null);
    }

    /**
     * Like {@link #getAddon(String, String, String)}, the optional parameters given by name,
     * e.g. {@code Map.of("serviceID", …)}. Allowed: serviceID, language.
     */
    public Object getAddon(String addonID, Map<String, ?> options) {
        Py.checkOptions(options, "getAddon", "serviceID", "language");
        return getAddon(addonID, Py.opt(options, "serviceID", String.class), Py.opt(options, "language", String.class));
    }

    /**
     * Retrieves the configuration of a specific add-on.
     *
     * @param addonID: The unique identifier of the add-on.
     * @param serviceID: Optional service ID to filter the results.
     *
     * @return A dictionary containing the configuration of the specified add-on.
     */
    public Object getAddonConfig(String addonID, String serviceID) {
        Object params = null, response = null, status_code = null;
        params = (Py.truthy(serviceID) ? (Object) Py.dict("serviceId", serviceID) : (Object) Py.dict());
        try {
            response = this.client.get(("/addons/" + Py.str(addonID) + "/config"), Py.m(Py.dict("Accept", "application/json")), Py.m(params));
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 500)) {
                return Py.dict("error", "Configuration can not be read due to internal error.");
            } else if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Add-on does not exist.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Add-on does not exist.");
        } else if (Py.eq(status_code, 500)) {
            return Py.dict("error", "Configuration can not be read due to internal error.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #getAddonConfig(String, String)} with default values for the remaining parameters. */
    public Object getAddonConfig(String addonID) {
        return getAddonConfig(addonID, null);
    }

    /**
     * Updates the configuration of a specific add-on and returns the updated configuration.
     *
     * @param addonID: The unique identifier of the add-on.
     * @param configData: A dictionary containing the new configuration settings.
     * @param serviceID: Optional service ID to specify the target service.
     *
     * @return A dictionary containing the updated configuration.
     */
    public Object updateAddonConfig(String addonID, Map<String, Object> configData, String serviceID) {
        Object data = null, response = null, status_code = null;
        data = Py.copy(configData);
        try {
            response = this.client.put(("/addons/" + Py.str(addonID) + "/config"), Py.m(Py.dict("Content-Type", "application/json", "Accept", "application/json")), Py.dumps(data), Py.m(Py.dict("serviceId", serviceID)));
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 500)) {
                return Py.dict("error", "Configuration can not be updated due to internal error.");
            } else if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Add-on does not exist.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Add-on does not exist.");
        } else if (Py.eq(status_code, 500)) {
            return Py.dict("error", "Configuration can not be updated due to internal error.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #updateAddonConfig(String, Map, String)} with default values for the remaining parameters. */
    public Object updateAddonConfig(String addonID, Map<String, Object> configData) {
        return updateAddonConfig(addonID, configData, null);
    }

    /**
     * Installs an add-on by its ID.
     *
     * @param addonID: The unique identifier of the add-on.
     * @param serviceID: Optional service ID to specify the target service.
     *
     * @return A dictionary containing the installation status.
     */
    public Object installAddon(String addonID, String serviceID) {
        Object data = null, response = null, status_code = null;
        data = (Py.truthy(serviceID) ? (Object) Py.dict("serviceId", serviceID) : (Object) Py.dict());
        try {
            response = this.client.post(("/addons/" + Py.str(addonID) + "/install"), null, null, Py.m(data));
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

    /** Like {@link #installAddon(String, String)} with default values for the remaining parameters. */
    public Object installAddon(String addonID) {
        return installAddon(addonID, null);
    }

    /**
     * Uninstalls an add-on by its ID.
     *
     * @param addonID: The unique identifier of the add-on.
     * @param serviceID: Optional service ID to specify the target service.
     *
     * @return A dictionary containing the uninstallation status.
     */
    public Object uninstallAddon(String addonID, String serviceID) {
        Object data = null, response = null, status_code = null;
        data = (Py.truthy(serviceID) ? (Object) Py.dict("serviceId", serviceID) : (Object) Py.dict());
        try {
            response = this.client.post(("/addons/" + Py.str(addonID) + "/uninstall"), null, null, Py.m(data));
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

    /** Like {@link #uninstallAddon(String, String)} with default values for the remaining parameters. */
    public Object uninstallAddon(String addonID) {
        return uninstallAddon(addonID, null);
    }

    /**
     * Retrieves a list of all available add-on services.
     *
     * @param language: Optional language preference for the response.
     *
     * @return A dictionary containing the available add-on services.
     */
    public Object getAddonServices(String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.get("/addons/services", Py.m(headers), Py.m(null));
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

    /** Like {@link #getAddonServices(String)} with default values for the remaining parameters. */
    public Object getAddonServices() {
        return getAddonServices(null);
    }

    /**
     * Retrieves a list of suggested add-ons for installation.
     *
     * @param language: Optional language preference for the response.
     *
     * @return A dictionary containing suggested add-ons.
     */
    public Object getAddonSuggestions(String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.get("/addons/suggestions", Py.m(headers), Py.m(null));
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

    /** Like {@link #getAddonSuggestions(String)} with default values for the remaining parameters. */
    public Object getAddonSuggestions() {
        return getAddonSuggestions(null);
    }

    /**
     * Retrieves a list of all available add-on types.
     *
     * @param language: Optional language preference for the response.
     *
     * @return A dictionary containing available add-on types.
     */
    public Object getAddonTypes(String serviceID, String language) {
        Object headers = null, params = null, response = null, status_code = null;
        params = (Py.truthy(serviceID) ? (Object) Py.dict("serviceId", serviceID) : (Object) Py.dict());
        headers = Py.dict("Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.get("/addons/types", Py.m(headers), Py.m(params));
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Service not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Service not found.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #getAddonTypes(String, String)} with default values for the remaining parameters. */
    public Object getAddonTypes() {
        return getAddonTypes(null, null);
    }

    /** Like {@link #getAddonTypes(String, String)} with default values for the remaining parameters. */
    public Object getAddonTypes(String serviceID) {
        return getAddonTypes(serviceID, null);
    }

    /**
     * Like {@link #getAddonTypes(String, String)}, the optional parameters given by name,
     * e.g. {@code Map.of("serviceID", …)}. Allowed: serviceID, language.
     */
    public Object getAddonTypes(Map<String, ?> options) {
        Py.checkOptions(options, "getAddonTypes", "serviceID", "language");
        return getAddonTypes(Py.opt(options, "serviceID", String.class), Py.opt(options, "language", String.class));
    }

    /**
     * Installs an add-on from a given URL.
     *
     * @param url: The URL of the add-on to install.
     *
     * @return A dictionary containing the installation status.
     */
    public Object installAddonFromUrl(String url) {
        Object encoded_url = null, endpoint = null, response = null, status_code = null;
        encoded_url = Py.quoteAll(url);
        endpoint = ("/addons/url/" + Py.str(encoded_url) + "/install");
        try {
            response = this.client.post(Py.str(endpoint), null, null, null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 400)) {
                return Py.dict("error", "The given URL is malformed or not valid.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 400)) {
            return Py.dict("error", "The given URL is malformed or not valid.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }
}
