package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;

/**
 * <p>Generated from Discovery.py of python-openhab-rest-client (tools/py2java.py).
 */
@SuppressWarnings({"unused", "unchecked"})
public class Discovery {

    private final OpenHABClient client;

    /**
     * Initializes the Discovery class with an OpenHABClient object.
     *
     * @param client an instance of OpenHABClient that is used for REST-API communication
     */
    public Discovery(OpenHABClient client) {
        this.client = client;
    }

    /**
     * Gets all bindings that support discovery.
     *
     * @return Eine Liste der Bindings als Strings.
     */
    public Object getDiscoveryBindings() {
        Object response = null, status_code = null;
        try {
            response = this.client.get("/discovery", Py.m(Py.dict("Accept", "application/json")), null);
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
     * Gets information about the discovery services for a binding.
     *
     * @param bindingId: The ID of the binding to get discovery information for.
     * @param language: Optional language parameter for the response (Accept-Language header).
     *
     * @return Information about the discovery service for the specified binding.
     */
    public Object getBindingInfo(String bindingID, String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.get(("/discovery/bindings/" + Py.str(bindingID) + "/info"), Py.m(headers), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Discovery service not found.");
            } else if (!Py.eq(status_code, 200)) {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return response;
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #getBindingInfo(String, String)} with default values for the remaining parameters. */
    public Object getBindingInfo(String bindingID) {
        return getBindingInfo(bindingID, null);
    }

    /**
     * Starts asynchronous discovery process for a binding and returns the timeout in seconds of the discovery operation.
     *
     * @param bindingID: The ID of the binding for which the discovery is to be started.
     * @param input: An input parameter to start the discovery.
     *
     * @return Timeout duration of the discovery operation in seconds.
     */
    public Object startBindingScan(String bindingID, String input) {
        Object params = null, response = null, status_code = null;
        params = Py.dict("input", input);
        try {
            response = this.client.post(("/discovery/bindings/" + Py.str(bindingID) + "/scan"), Py.m(Py.dict("Accept", "text/plain")), null, Py.m(params));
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

    /** Like {@link #startBindingScan(String, String)} with default values for the remaining parameters. */
    public Object startBindingScan(String bindingID) {
        return startBindingScan(bindingID, null);
    }
}
