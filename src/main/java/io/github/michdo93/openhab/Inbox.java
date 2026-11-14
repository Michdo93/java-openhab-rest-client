package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;

/**
 * <p>Generated from Inbox.py of python-openhab-rest-client (tools/py2java.py).
 */
@SuppressWarnings({"unused", "unchecked"})
public class Inbox {

    private final OpenHABClient client;

    /**
     * Initializes the Inbox class with an OpenHABClient object.
     *
     * @param client an instance of OpenHABClient that is used for REST-API communication
     */
    public Inbox(OpenHABClient client) {
        this.client = client;
    }

    /**
     * Get all discovered things.
     *
     * @param includeIgnored: Whether ignored entries should also be included (default: True).
     *
     * @return A list of discovered things with details such as UID, flag, label, and properties.
     */
    public Object getDiscoveredThings(Boolean includeIgnored) {
        if (includeIgnored == null) {
            includeIgnored = true;
        }
        Object response = null, status_code = null;
        try {
            response = this.client.get("/inbox", Py.m(Py.dict("Accept", "application/json")), Py.m(Py.dict("includeIgnored", Py.lower(Py.str(includeIgnored)))));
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

    /** Like {@link #getDiscoveredThings(Boolean)} with default values for the remaining parameters. */
    public Object getDiscoveredThings() {
        return getDiscoveredThings(null);
    }

    /**
     * Removes the discovery result from the inbox.
     *
     * @param thingUID: The UID of the discovered thing to be removed.
     *
     * @return The API response to the delete request.
     */
    public Object removeDiscoveryResult(String thingUID) {
        Object response = null, status_code = null;
        try {
            response = this.client.delete(("/inbox/" + Py.str(thingUID)), null, null, null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Discovery result not found in the inbox.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Discovery result not found in the inbox.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Approves the discovery result by adding the thing to the registry.
     *
     * @param thingUID: The UID of the discovered thing.
     * @param thingLabel: The new name of the thing.
     * @param newThingID: Optional: The new thing ID.
     * @param language: Optional: Language preference for the response.
     *
     * @return The API response to the approval request.
     */
    public Object approveDiscoveryResult(String thingUID, String thingLabel, String newThingID, String language) {
        Object response = null, status_code = null;
        try {
            response = this.client.post(("/inbox/" + Py.str(thingUID) + "/approve"), Py.m((Py.truthy(language) ? (Object) Py.dict("Accept-Language", language, "Content-Type", "text/plain") : (Object) Py.dict("Content-Type", "text/plain"))), thingLabel, Py.m((Py.truthy(newThingID) ? (Object) Py.dict("newThingId", newThingID) : (Object) Py.dict())));
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 400)) {
                return Py.dict("error", "Invalid new thing ID.");
            } else if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Thing unable to be approved.");
            } else if (Py.eq(status_code, 409)) {
                return Py.dict("error", "No binding found that supports this thing.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 400)) {
            return Py.dict("error", "Invalid new thing ID.");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Thing unable to be approved.");
        } else if (Py.eq(status_code, 409)) {
            return Py.dict("error", "No binding found that supports this thing.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #approveDiscoveryResult(String, String, String, String)} with default values for the remaining parameters. */
    public Object approveDiscoveryResult(String thingUID, String thingLabel) {
        return approveDiscoveryResult(thingUID, thingLabel, null, null);
    }

    /** Like {@link #approveDiscoveryResult(String, String, String, String)} with default values for the remaining parameters. */
    public Object approveDiscoveryResult(String thingUID, String thingLabel, String newThingID) {
        return approveDiscoveryResult(thingUID, thingLabel, newThingID, null);
    }

    /**
     * Like {@link #approveDiscoveryResult(String, String, String, String)}, the optional parameters given by name,
     * e.g. {@code Map.of("newThingID", …)}. Allowed: newThingID, language.
     */
    public Object approveDiscoveryResult(String thingUID, String thingLabel, Map<String, ?> options) {
        Py.checkOptions(options, "approveDiscoveryResult", "newThingID", "language");
        return approveDiscoveryResult(thingUID, thingLabel, Py.opt(options, "newThingID", String.class), Py.opt(options, "language", String.class));
    }

    /**
     * Flags a discovery result as ignored for further processing.
     *
     * @param thingUID: The UID of the discovered thing.
     *
     * @return The API response to the ignore request.
     */
    public Object ignoreDiscoveryResult(String thingUID) {
        Object response = null, status_code = null;
        try {
            response = this.client.post(("/inbox/" + Py.str(thingUID) + "/ignore"), null, null, null);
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
     * Removes the ignore flag from a discovery result.
     *
     * @param thingUID: The UID of the discovered thing.
     *
     * @return The API response to the unignore request.
     */
    public Object unignoreDiscoveryResult(String thingUID) {
        Object response = null, status_code = null;
        try {
            response = this.client.post(("/inbox/" + Py.str(thingUID) + "/unignore"), null, null, null);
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
