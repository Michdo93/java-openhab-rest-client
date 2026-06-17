package io.github.michdo93.openhab;

import java.util.Map;
import static io.github.michdo93.openhab.OpenHABClient.headers;
import static io.github.michdo93.openhab.OpenHABClient.params;

/** openHAB Channel Types REST API – /rest/channel-types */
public class ChannelTypes {

    private final OpenHABClient client;

    public ChannelTypes(OpenHABClient client) { this.client = client; }

    /** GET /rest/channel-types */
    public Object getChannelTypes() throws OpenHABException {
        return getChannelTypes(null, null);
    }

    public Object getChannelTypes(String bindingId, String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/channel-types", h, params("bindingId", bindingId));
    }

    /** GET /rest/channel-types/{channelTypeUID} */
    public Object getChannelType(String channelTypeUID) throws OpenHABException {
        return getChannelType(channelTypeUID, null);
    }

    public Object getChannelType(String channelTypeUID, String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/channel-types/" + channelTypeUID, h, null);
    }

    /** GET /rest/channel-types/{channelTypeUID}/linkableItemTypes */
    public Object getLinkableItemTypes(String channelTypeUID) throws OpenHABException {
        return client.get("/channel-types/" + channelTypeUID + "/linkableItemTypes",
                headers("Accept", "application/json"), null);
    }
}
