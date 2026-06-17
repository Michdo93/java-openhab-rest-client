package io.github.michdo93.openhab;

import static io.github.michdo93.openhab.OpenHABClient.headers;
import static io.github.michdo93.openhab.OpenHABClient.params;

/** openHAB Inbox (Discovery Results) REST API – /rest/inbox */
public class Inbox {

    private final OpenHABClient client;

    public Inbox(OpenHABClient client) { this.client = client; }

    /** GET /rest/inbox – list all discovered things */
    public Object getDiscoveredThings() throws OpenHABException {
        return client.get("/inbox", headers("Accept", "application/json"), null);
    }

    /**
     * POST /rest/inbox/{thingUID}/approve
     * Approve a discovered Thing and add it to the registry.
     *
     * @param thingUID    UID of the inbox entry
     * @param thingLabel  label for the new Thing
     * @param newThingId  optional new thing ID (may be null)
     */
    public Object approve(String thingUID, String thingLabel,
                           String newThingId) throws OpenHABException {
        return client.post("/inbox/" + thingUID + "/approve",
                headers("Content-Type", "text/plain"),
                thingLabel,
                params("newThingId", newThingId));
    }

    /** DELETE /rest/inbox/{thingUID} – remove an inbox entry */
    public Object delete(String thingUID) throws OpenHABException {
        return client.delete("/inbox/" + thingUID);
    }

    /**
     * POST /rest/inbox/{thingUID}/ignore
     * Flag an inbox entry as ignored.
     */
    public Object ignore(String thingUID) throws OpenHABException {
        return client.post("/inbox/" + thingUID + "/ignore", null, null, null);
    }

    /**
     * POST /rest/inbox/{thingUID}/unignore
     * Remove the ignored flag from an inbox entry.
     */
    public Object unignore(String thingUID) throws OpenHABException {
        return client.post("/inbox/" + thingUID + "/unignore", null, null, null);
    }
}
