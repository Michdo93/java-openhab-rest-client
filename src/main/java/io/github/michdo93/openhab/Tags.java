package io.github.michdo93.openhab;

import java.util.Map;
import static io.github.michdo93.openhab.OpenHABClient.headers;
import static io.github.michdo93.openhab.OpenHABClient.params;

/** openHAB Semantic Tags REST API – /rest/tags */
public class Tags {

    private final OpenHABClient client;

    public Tags(OpenHABClient client) { this.client = client; }

    /** GET /rest/tags */
    public Object getTags() throws OpenHABException {
        return getTags(null, null);
    }

    public Object getTags(String language, String type) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/tags", h, params("type", type));
    }

    /** GET /rest/tags/{tagId} */
    public Object getTag(String tagId) throws OpenHABException {
        return getTag(tagId, null);
    }

    public Object getTag(String tagId, String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/tags/" + tagId, h, null);
    }

    /** POST /rest/tags – create a new semantic tag */
    public Object createTag(String tagJson) throws OpenHABException {
        return client.post("/tags",
                headers("Content-Type", "application/json", "Accept", "application/json"),
                tagJson, null);
    }

    /** PUT /rest/tags/{tagId} – update an existing semantic tag */
    public Object updateTag(String tagId, String tagJson) throws OpenHABException {
        return client.put("/tags/" + tagId,
                headers("Content-Type", "application/json", "Accept", "application/json"),
                tagJson, null);
    }

    /** DELETE /rest/tags/{tagId} */
    public Object deleteTag(String tagId) throws OpenHABException {
        return client.delete("/tags/" + tagId);
    }
}
