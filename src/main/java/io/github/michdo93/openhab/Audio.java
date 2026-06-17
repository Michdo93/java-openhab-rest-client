package io.github.michdo93.openhab;

import static io.github.michdo93.openhab.OpenHABClient.headers;

/** openHAB Audio REST API – /rest/audio */
public class Audio {

    private final OpenHABClient client;

    public Audio(OpenHABClient client) { this.client = client; }

    /** GET /rest/audio/defaultsink */
    public Object getDefaultSink() throws OpenHABException {
        return client.get("/audio/defaultsink", headers("Accept", "application/json"), null);
    }

    /** GET /rest/audio/defaultsource */
    public Object getDefaultSource() throws OpenHABException {
        return client.get("/audio/defaultsource", headers("Accept", "application/json"), null);
    }

    /** GET /rest/audio/sinks */
    public Object getSinks() throws OpenHABException {
        return client.get("/audio/sinks", headers("Accept", "application/json"), null);
    }

    /** GET /rest/audio/sources */
    public Object getSources() throws OpenHABException {
        return client.get("/audio/sources", headers("Accept", "application/json"), null);
    }
}
