package io.github.michdo93.openhab;

import static io.github.michdo93.openhab.OpenHABClient.params;

/** openHAB General Events SSE API. */
public class Events {

    private final OpenHABClient client;

    public Events(OpenHABClient client) { this.client = client; }

    public SSEConnection getEvents() throws OpenHABException {
        return client.executeSSE(client.getBaseUrl() + "/rest/events");
    }

    public SSEConnection getEvents(String topics) throws OpenHABException {
        String url = client.getBaseUrl() + "/rest/events"
                + (topics != null ? "?topics=" + topics : "");
        return client.executeSSE(url);
    }

    public SSEConnection initiateStateTracker() throws OpenHABException {
        return client.executeSSE(client.getBaseUrl() + "/rest/events/states");
    }

    public Object updateSSEConnectionItems(String connectionID,
                                           String itemsJson) throws OpenHABException {
        return client.post("/events/states/" + connectionID,
                OpenHABClient.headers("Content-Type", "application/json"), itemsJson, null);
    }
}
