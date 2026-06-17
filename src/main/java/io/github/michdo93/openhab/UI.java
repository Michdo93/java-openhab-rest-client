package io.github.michdo93.openhab;

import static io.github.michdo93.openhab.OpenHABClient.headers;

/** openHAB UI REST API – /rest/ui */
public class UI {

    private final OpenHABClient client;

    public UI(OpenHABClient client) { this.client = client; }

    // ── Tiles ─────────────────────────────────────────────────────────────────

    /** GET /rest/ui/tiles */
    public Object getUITiles() throws OpenHABException {
        return client.get("/ui/tiles", headers("Accept", "application/json"), null);
    }

    /** GET /rest/ui/tiles/{id} */
    public Object getUITile(String id) throws OpenHABException {
        return client.get("/ui/tiles/" + id, headers("Accept", "application/json"), null);
    }

    /** PUT /rest/ui/tiles/{id} */
    public Object addOrUpdateUITile(String id, String tileJson) throws OpenHABException {
        return client.put("/ui/tiles/" + id,
                headers("Content-Type", "application/json", "Accept", "application/json"),
                tileJson, null);
    }

    /** DELETE /rest/ui/tiles/{id} */
    public Object removeUITile(String id) throws OpenHABException {
        return client.delete("/ui/tiles/" + id);
    }

    // ── Components ────────────────────────────────────────────────────────────

    /** GET /rest/ui/components/{namespace} */
    public Object getRegisteredUIComponents(String namespace) throws OpenHABException {
        return client.get("/ui/components/" + namespace,
                headers("Accept", "application/json"), null);
    }

    /** GET /rest/ui/components/{namespace}/{componentUID} */
    public Object getRegisteredUIComponent(String namespace, String componentUID) throws OpenHABException {
        return client.get("/ui/components/" + namespace + "/" + componentUID,
                headers("Accept", "application/json"), null);
    }

    /** POST /rest/ui/components/{namespace} */
    public Object addRegisteredUIComponent(String namespace, String componentJson) throws OpenHABException {
        return client.post("/ui/components/" + namespace,
                headers("Content-Type", "application/json", "Accept", "application/json"),
                componentJson, null);
    }

    /** PUT /rest/ui/components/{namespace}/{componentUID} */
    public Object updateRegisteredUIComponent(String namespace, String componentUID,
                                               String componentJson) throws OpenHABException {
        return client.put("/ui/components/" + namespace + "/" + componentUID,
                headers("Content-Type", "application/json", "Accept", "application/json"),
                componentJson, null);
    }

    /** DELETE /rest/ui/components/{namespace}/{componentUID} */
    public Object removeRegisteredUIComponent(String namespace, String componentUID) throws OpenHABException {
        return client.delete("/ui/components/" + namespace + "/" + componentUID);
    }
}
