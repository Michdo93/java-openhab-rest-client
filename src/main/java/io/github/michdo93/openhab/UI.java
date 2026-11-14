package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;

/**
 * <p>Generated from UI.py of python-openhab-rest-client (tools/py2java.py).
 */
@SuppressWarnings({"unused", "unchecked"})
public class UI {

    private final OpenHABClient client;

    /**
     * Initializes the UI class with an OpenHABClient object.
     *
     * @param client an instance of OpenHABClient that is used for REST-API communication
     */
    public UI(OpenHABClient client) {
        this.client = client;
    }

    /**
     * Get all registered UI components in the specified namespace.
     *
     * @param namespace: The namespace for which UI components should be retrieved.
     * @param summary: If True, only summary fields will be returned.
     *
     * @return A list of UI components (JSON).
     */
    public Object getUIComponents(String namespace, Boolean summary) {
        if (summary == null) {
            summary = false;
        }
        Object response = null, status_code = null;
        try {
            response = this.client.get(("/ui/components/" + Py.str(namespace)), Py.m(Py.dict("Accept", "application/json")), Py.m((Py.truthy(summary) ? (Object) Py.dict("summary", summary) : (Object) Py.dict())));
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

    /** Like {@link #getUIComponents(String, Boolean)} with default values for the remaining parameters. */
    public Object getUIComponents(String namespace) {
        return getUIComponents(namespace, null);
    }

    /**
     * Add a UI component in the specified namespace.
     *
     * @param namespace: The namespace where the UI component should be added.
     * @param componentData: The data of the UI component (JSON) to be added.
     *
     * @return The response to the request (JSON).
     */
    public Object addUIComponent(String namespace, Object componentData) {
        Object response = null, status_code = null;
        try {
            response = this.client.post(("/ui/components/" + Py.str(namespace)), Py.m(Py.dict("Content-Type", "application/json", "Accept", "application/json")), Py.dumps(componentData), null);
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
     * Get a specific UI component in the specified namespace.
     *
     * @param namespace: The namespace where the UI component is located.
     * @param componentUID: The UID of the UI component to retrieve.
     *
     * @return The UI component (JSON).
     */
    public Object getUIComponent(String namespace, String componentUID) {
        Object response = null, status_code = null;
        try {
            response = this.client.get(("/ui/components/" + Py.str(namespace) + "/" + Py.str(componentUID)), Py.m(Py.dict("Accept", "application/json")), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Component not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Component not found.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Update a specific UI component in the specified namespace.
     *
     * @param namespace: The namespace where the UI component should be updated.
     * @param componentUID: The UID of the UI component to update.
     * @param componentData: The new data for the UI component (JSON).
     *
     * @return The response to the request (JSON).
     */
    public Object updateUIComponent(String namespace, String componentUID, Object componentData) {
        Object response = null, status_code = null;
        try {
            response = this.client.put(("/ui/components/" + Py.str(namespace) + "/" + Py.str(componentUID)), Py.m(Py.dict("Content-Type", "application/json", "Accept", "application/json")), Py.dumps(componentData), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Component not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Component not found.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Remove a specific UI component in the specified namespace.
     *
     * @param namespace: The namespace where the UI component should be removed.
     * @param componentUID: The UID of the UI component to delete.
     *
     * @return The response to the request (JSON).
     */
    public Object deleteUIComponent(String namespace, String componentUID) {
        Object response = null, status_code = null;
        try {
            response = this.client.delete(("/ui/components/" + Py.str(namespace) + "/" + Py.str(componentUID)), null, null, null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Component not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Component not found.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Get all registered UI tiles.
     *
     * @return A list of UI tiles (JSON).
     */
    public Object getUITiles() {
        Object response = null, status_code = null;
        try {
            response = this.client.get("/ui/tiles", Py.m(Py.dict("Accept", "application/json")), null);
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
}
