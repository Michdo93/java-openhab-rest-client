package io.github.michdo93.openhab;

import static io.github.michdo93.openhab.OpenHABClient.headers;

/** openHAB Logging REST API – /rest/logging */
public class Logging {

    private final OpenHABClient client;

    public Logging(OpenHABClient client) { this.client = client; }

    /** GET /rest/logging – list all loggers */
    public Object getLoggers() throws OpenHABException {
        return client.get("/logging", headers("Accept", "application/json"), null);
    }

    /** GET /rest/logging/{loggerName} */
    public Object getLogger(String loggerName) throws OpenHABException {
        return client.get("/logging/" + loggerName, headers("Accept", "application/json"), null);
    }

    /**
     * PUT /rest/logging/{loggerName}
     * Create or update a logger with the given severity level.
     *
     * @param loggerName  fully-qualified logger name, e.g. {@code org.openhab.core}
     * @param level       one of TRACE, DEBUG, INFO, WARN, ERROR
     */
    public Object modifyOrAddLogger(String loggerName, String level) throws OpenHABException {
        String json = "{\"loggerName\":\"" + loggerName + "\",\"level\":\"" + level + "\"}";
        return client.put("/logging/" + loggerName,
                headers("Content-Type", "application/json", "Accept", "application/json"),
                json, null);
    }

    /** DELETE /rest/logging/{loggerName} */
    public Object removeLogger(String loggerName) throws OpenHABException {
        return client.delete("/logging/" + loggerName);
    }
}
