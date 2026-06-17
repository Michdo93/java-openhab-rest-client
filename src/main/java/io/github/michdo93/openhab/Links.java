package io.github.michdo93.openhab;

import static io.github.michdo93.openhab.OpenHABClient.headers;
import static io.github.michdo93.openhab.OpenHABClient.params;

/** openHAB Channel Links REST API – /rest/links */
public class Links {

    private final OpenHABClient client;

    public Links(OpenHABClient client) { this.client = client; }

    /** GET /rest/links */
    public Object getLinks() throws OpenHABException {
        return getLinks(null, null);
    }

    public Object getLinks(String itemName, String channelUID) throws OpenHABException {
        return client.get("/links", headers("Accept", "application/json"),
                params("itemName", itemName, "channelUID", channelUID));
    }

    /** GET /rest/links/{itemName}/{channelUID} */
    public Object getLink(String itemName, String channelUID) throws OpenHABException {
        return client.get("/links/" + itemName + "/" + encode(channelUID),
                headers("Accept", "application/json"), null);
    }

    /**
     * PUT /rest/links/{itemName}/{channelUID}
     *
     * @param linkJson  JSON body, e.g. {@code {"configuration":{}}} (may be null for empty body)
     */
    public Object link(String itemName, String channelUID, String linkJson) throws OpenHABException {
        return client.put("/links/" + itemName + "/" + encode(channelUID),
                headers("Content-Type", "application/json"), linkJson, null);
    }

    /** Convenience – link with empty configuration. */
    public Object link(String itemName, String channelUID) throws OpenHABException {
        return link(itemName, channelUID, "{\"configuration\":{}}");
    }

    /** DELETE /rest/links/{itemName}/{channelUID} */
    public Object unlink(String itemName, String channelUID) throws OpenHABException {
        return client.delete("/links/" + itemName + "/" + encode(channelUID));
    }

    /** GET /rest/links/orphan */
    public Object getOrphanLinks() throws OpenHABException {
        return client.get("/links/orphan", headers("Accept", "application/json"), null);
    }

    /** DELETE /rest/links/purge – remove all orphan links */
    public Object purgeUnusedLinks() throws OpenHABException {
        return client.delete("/links/purge");
    }

    // channelUIDs contain colons which must be percent-encoded in path segments
    private static String encode(String channelUID) {
        return channelUID == null ? "" : channelUID.replace(":", "%3A");
    }
}
