package io.github.michdo93.openhab;

import static io.github.michdo93.openhab.OpenHABClient.headers;

/** openHAB UUID REST API – GET /rest/uuid */
public class UUID {

    private final OpenHABClient client;

    public UUID(OpenHABClient client) { this.client = client; }

    public Object getUUID() throws OpenHABException {
        return client.get("/uuid", headers("Accept", "text/plain"), null);
    }
}
