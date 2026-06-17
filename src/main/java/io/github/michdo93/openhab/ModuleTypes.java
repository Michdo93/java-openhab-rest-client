package io.github.michdo93.openhab;

import java.util.Map;
import static io.github.michdo93.openhab.OpenHABClient.headers;
import static io.github.michdo93.openhab.OpenHABClient.params;

/** openHAB Module Types REST API – /rest/module-types */
public class ModuleTypes {

    private final OpenHABClient client;

    public ModuleTypes(OpenHABClient client) { this.client = client; }

    /**
     * GET /rest/module-types
     *
     * @param type  filter by module type: trigger, condition, action (may be null)
     */
    public Object getModuleTypes() throws OpenHABException {
        return getModuleTypes(null, null);
    }

    public Object getModuleTypes(String type, String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/module-types", h, params("type", type));
    }

    /** GET /rest/module-types/{moduleTypeUID} */
    public Object getModuleType(String moduleTypeUID) throws OpenHABException {
        return getModuleType(moduleTypeUID, null);
    }

    public Object getModuleType(String moduleTypeUID, String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/module-types/" + moduleTypeUID, h, null);
    }
}
