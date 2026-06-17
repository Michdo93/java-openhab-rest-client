package io.github.michdo93.openhab;

import static io.github.michdo93.openhab.OpenHABClient.headers;

/** openHAB System Info REST API. */
public class Systeminfo {

    private final OpenHABClient client;

    public Systeminfo(OpenHABClient client) { this.client = client; }

    /** GET /rest/systeminfo */
    public Object getSystemInfo() throws OpenHABException {
        return client.get("/systeminfo", headers("Accept", "application/json"), null);
    }

    /** GET /rest/systeminfo/uom */
    public Object getUoMInfo() throws OpenHABException {
        return client.get("/systeminfo/uom", headers("Accept", "application/json"), null);
    }
}
