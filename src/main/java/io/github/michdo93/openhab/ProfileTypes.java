package io.github.michdo93.openhab;

import java.util.Map;
import static io.github.michdo93.openhab.OpenHABClient.headers;
import static io.github.michdo93.openhab.OpenHABClient.params;

/** openHAB Profile Types REST API – /rest/profile-types */
public class ProfileTypes {

    private final OpenHABClient client;

    public ProfileTypes(OpenHABClient client) { this.client = client; }

    /**
     * GET /rest/profile-types
     *
     * @param channelTypeUID  optional filter
     * @param itemType        optional filter
     */
    public Object getProfileTypes() throws OpenHABException {
        return getProfileTypes(null, null, null);
    }

    public Object getProfileTypes(String channelTypeUID, String itemType,
                                   String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/profile-types", h,
                params("channelTypeUID", channelTypeUID, "itemType", itemType));
    }
}
