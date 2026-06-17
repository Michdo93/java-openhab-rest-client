package io.github.michdo93.openhab;

import static io.github.michdo93.openhab.OpenHABClient.headers;

/** openHAB Transformations REST API – /rest/transformations */
public class Transformations {

    private final OpenHABClient client;

    public Transformations(OpenHABClient client) { this.client = client; }

    /** GET /rest/transformations – list all transformations */
    public Object getTransformations() throws OpenHABException {
        return client.get("/transformations", headers("Accept", "application/json"), null);
    }

    /** GET /rest/transformations/{uid} */
    public Object getTransformation(String uid) throws OpenHABException {
        return client.get("/transformations/" + uid, headers("Accept", "application/json"), null);
    }

    /**
     * PUT /rest/transformations/{uid}
     * Create or update a transformation.
     */
    public Object updateTransformation(String uid, String transformationJson) throws OpenHABException {
        return client.put("/transformations/" + uid,
                headers("Content-Type", "application/json", "Accept", "application/json"),
                transformationJson, null);
    }

    /** DELETE /rest/transformations/{uid} */
    public Object deleteTransformation(String uid) throws OpenHABException {
        return client.delete("/transformations/" + uid);
    }

    /** GET /rest/transformations/services – list available transformation services */
    public Object getTransformationServices() throws OpenHABException {
        return client.get("/transformations/services", headers("Accept", "application/json"), null);
    }
}
