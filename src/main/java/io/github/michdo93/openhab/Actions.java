package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;

/**
 * <p>Generated from Actions.py of python-openhab-rest-client (tools/py2java.py).
 */
@SuppressWarnings({"unused", "unchecked"})
public class Actions {

    private final OpenHABClient client;

    /**
     * Initializes the Actions class with an OpenHABClient object.
     *
     * @param client an instance of OpenHABClient that is used for REST-API communication
     */
    public Actions(OpenHABClient client) {
        this.client = client;
    }

    /**
     * Get all available actions for provided thing UID.
     *
     * @param thingUID: The UID of the thing for which actions are to be retrieved.
     * @param language: (Optional) Language setting for the Accept-Language headers.
     *
     * @return A list of actions.
     */
    public Object getActions(String thingUID, String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.get(("/actions/" + Py.str(thingUID)), Py.m(headers), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 204)) {
                return Py.dict("error", "No actions found.");
            } else if (Py.eq(status_code, 404)) {
                return Py.dict("error", ("Thing not found: " + Py.str(thingUID)));
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 204)) {
            return Py.dict("error", "No actions found.");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", ("Thing not found: " + Py.str(thingUID)));
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #getActions(String, String)} with default values for the remaining parameters. */
    public Object getActions(String thingUID) {
        return getActions(thingUID, null);
    }

    /**
     * Executes a thing action.
     *
     * @param thingUID: The UID of the thing on which the action is to be executed.
     * @param actionUID: The UID of the action to be executed.
     * @param actionInputs: The inputs for the action as a dictionary.
     * @param language: (Optional) Language setting for the Accept-Language headers.
     *
     * @return A response from the server.
     */
    public Object executeAction(String thingUID, String actionUID, Map<String, Object> actionInputs, String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Content-Type", "application/json", "Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.post(("/actions/" + Py.str(thingUID) + "/" + Py.str(actionUID)), Py.m(headers), Py.dumps(actionInputs), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Action not found.");
            } else if (Py.eq(status_code, 500)) {
                return Py.dict("error", "Creation of action handler or execution failed.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Action not found.");
        } else if (Py.eq(status_code, 500)) {
            return Py.dict("error", "Creation of action handler or execution failed.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #executeAction(String, String, Map, String)} with default values for the remaining parameters. */
    public Object executeAction(String thingUID, String actionUID, Map<String, Object> actionInputs) {
        return executeAction(thingUID, actionUID, actionInputs, null);
    }
}
