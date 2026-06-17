package io.github.michdo93.openhab;

import static io.github.michdo93.openhab.OpenHABClient.headers;

/** openHAB Discovery REST API – /rest/discovery */
public class Discovery {

    private final OpenHABClient client;

    public Discovery(OpenHABClient client) { this.client = client; }

    /** GET /rest/discovery – list bindings that support discovery */
    public Object getDiscoveryBindings() throws OpenHABException {
        return client.get("/discovery", headers("Accept", "application/json"), null);
    }

    /**
     * POST /rest/discovery/bindings/{bindingId}/scan
     * Trigger a discovery scan for the given binding.
     *
     * @return scan timeout in seconds
     */
    public Object scan(String bindingId) throws OpenHABException {
        return client.post("/discovery/bindings/" + bindingId + "/scan",
                headers("Accept", "text/plain"), null, null);
    }
}
