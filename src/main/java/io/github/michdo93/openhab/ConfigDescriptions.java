package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;

/**
 * <p>Generated from ConfigDescriptions.py of python-openhab-rest-client (tools/py2java.py).
 */
@SuppressWarnings({"unused", "unchecked"})
public class ConfigDescriptions {

    private final OpenHABClient client;

    /**
     * Initializes the ConfigDescriptions class with an OpenHABClient object.
     *
     * @param client an instance of OpenHABClient that is used for REST-API communication
     */
    public ConfigDescriptions(OpenHABClient client) {
        this.client = client;
    }

    /**
     * Retrieves all available config descriptions.
     *
     * @param language: Optional headers 'Accept-Language' to specify the preferred language.
     * @param scheme: Optional query parameter to filter results by a specific scheme.
     *
     * @return A list of configuration descriptions.
     */
    public Object getConfigDescriptions(String scheme, String language) {
        Object headers = null, params = null, response = null, status_code = null;
        headers = Py.dict("Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        params = Py.dict();
        if (Py.truthy(scheme)) {
            Py.set(params, "scheme", scheme);
        }
        try {
            response = this.client.get("/config-descriptions", Py.m(headers), Py.m(params));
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

    /** Like {@link #getConfigDescriptions(String, String)} with default values for the remaining parameters. */
    public Object getConfigDescriptions() {
        return getConfigDescriptions(null, null);
    }

    /** Like {@link #getConfigDescriptions(String, String)} with default values for the remaining parameters. */
    public Object getConfigDescriptions(String scheme) {
        return getConfigDescriptions(scheme, null);
    }

    /**
     * Like {@link #getConfigDescriptions(String, String)}, the optional parameters given by name,
     * e.g. {@code Map.of("scheme", …)}. Allowed: scheme, language.
     */
    public Object getConfigDescriptions(Map<String, ?> options) {
        Py.checkOptions(options, "getConfigDescriptions", "scheme", "language");
        return getConfigDescriptions(Py.opt(options, "scheme", String.class), Py.opt(options, "language", String.class));
    }

    /**
     * Retrieves a config description by URI.
     *
     * @param uri: The URI of the requested configuration description.
     * @param language: Optional headers 'Accept-Language' to specify the preferred language.
     *
     * @return Details of the specific configuration description.
     */
    public Object getConfigDescription(String uri, String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.get(("/config-descriptions/" + Py.str(uri)), Py.m(headers), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 400)) {
                return Py.dict("error", "Invalid URI syntax.");
            } else if (Py.eq(status_code, 404)) {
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
        } else if (Py.eq(status_code, 400)) {
            return Py.dict("error", "Invalid URI syntax.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #getConfigDescription(String, String)} with default values for the remaining parameters. */
    public Object getConfigDescription(String uri) {
        return getConfigDescription(uri, null);
    }
}
