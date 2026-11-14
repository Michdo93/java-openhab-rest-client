package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;

/**
 * <p>Generated from Logging.py of python-openhab-rest-client (tools/py2java.py).
 */
@SuppressWarnings({"unused", "unchecked"})
public class Logging {

    private final OpenHABClient client;

    /**
     * Initializes the Logging class with an OpenHABClient object.
     *
     * @param client an instance of OpenHABClient that is used for REST-API communication
     */
    public Logging(OpenHABClient client) {
        this.client = client;
    }

    /**
     * Get all loggers.
     *
     * @return A list of loggers with names and levels.
     */
    public Object getLoggers() {
        Object response = null, status_code = null;
        try {
            response = this.client.get("/logging", Py.m(Py.dict("Accept", "application/json")), null);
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
     * Get a single logger.
     *
     * @param loggerName: The name of the logger.
     *
     * @return The logger with the specified name and level.
     */
    public Object getLogger(String loggerName) {
        Object response = null, status_code = null;
        try {
            response = this.client.get(("/logging/" + Py.str(loggerName)), Py.m(Py.dict("Accept", "application/json")), null);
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
     * Modify or add a logger.
     *
     * @param loggerName: The name of the logger.
     * @param level: The level of the logger.
     *
     * @return The API response after modification or addition.
     */
    public Object modifyOrAddLogger(String loggerName, String level) {
        Object data = null, response = null, status_code = null;
        data = Py.dict("loggerName", loggerName, "level", level);
        try {
            response = this.client.put(("/logging/" + Py.str(loggerName)), Py.m(Py.dict("Content-Type", "application/json")), Py.dumps(data), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 400)) {
                return Py.dict("error", "Payload is invalid.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 400)) {
            return Py.dict("error", "Payload is invalid.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Remove a single logger.
     *
     * @param loggerName: The name of the logger.
     *
     * @return The API response after removing the logger.
     */
    public Object removeLogger(String loggerName) {
        Object response = null, status_code = null;
        try {
            response = this.client.delete(("/logging/" + Py.str(loggerName)), null, null, null);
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
