package io.github.michdo93.openhab;

import java.util.Map;
import static io.github.michdo93.openhab.OpenHABClient.headers;
import static io.github.michdo93.openhab.OpenHABClient.params;

/** openHAB Actions REST API – /rest/actions */
public class Actions {

    private final OpenHABClient client;

    public Actions(OpenHABClient client) { this.client = client; }

    /** GET /rest/actions – list all available actions */
    public Object getActions() throws OpenHABException {
        return client.get("/actions", headers("Accept", "application/json"), null);
    }

    /** GET /rest/actions/{thingUID} – get actions for a specific Thing */
    public Object getActions(String thingUID) throws OpenHABException {
        return client.get("/actions/" + thingUID, headers("Accept", "application/json"), null);
    }

    /**
     * POST /rest/actions/{thingUID}/{actionUid}
     * Execute an action on a Thing.
     *
     * @param thingUID   UID of the Thing
     * @param actionUid  UID of the action
     * @param inputJson  JSON string with input parameters (may be null)
     */
    public Object executeAction(String thingUID, String actionUid,
                                String inputJson) throws OpenHABException {
        Map<String, String> h = headers("Content-Type", "application/json", "Accept", "application/json");
        return client.post("/actions/" + thingUID + "/" + actionUid, h, inputJson, null);
    }
}
