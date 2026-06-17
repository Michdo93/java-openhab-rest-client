package io.github.michdo93.openhab;

import java.util.Map;
import static io.github.michdo93.openhab.OpenHABClient.headers;
import static io.github.michdo93.openhab.OpenHABClient.params;

/** openHAB Thing Types REST API – /rest/thing-types */
public class ThingTypes {

    private final OpenHABClient client;

    public ThingTypes(OpenHABClient client) { this.client = client; }

    /** GET /rest/thing-types */
    public Object getThingTypes() throws OpenHABException {
        return getThingTypes(null, null);
    }

    public Object getThingTypes(String bindingId, String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/thing-types", h, params("bindingId", bindingId));
    }

    /** GET /rest/thing-types/{thingTypeUID} */
    public Object getThingType(String thingTypeUID) throws OpenHABException {
        return getThingType(thingTypeUID, null);
    }

    public Object getThingType(String thingTypeUID, String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/thing-types/" + thingTypeUID, h, null);
    }
}
