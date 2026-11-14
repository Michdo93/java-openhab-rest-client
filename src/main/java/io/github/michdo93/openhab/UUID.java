package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;

/**
 * <p>Generated from UUID.py of python-openhab-rest-client (tools/py2java.py).
 */
@SuppressWarnings({"unused", "unchecked"})
public class UUID {

    private final OpenHABClient client;

    /**
     * Initializes the UUID class with an OpenHABClient object.
     *
     * @param client an instance of OpenHABClient that is used for REST-API communication
     */
    public UUID(OpenHABClient client) {
        this.client = client;
    }

    /**
     * A unified unique id.
     *
     * @return The UUID as String.
     */
    public Object getUUID() {
        Object response = null, status_code = null;
        try {
            response = this.client.get("/uuid", Py.m(Py.dict("Accept", "text/plain")), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return Py.strip(response);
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
