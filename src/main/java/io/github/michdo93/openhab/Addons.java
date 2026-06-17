package io.github.michdo93.openhab;

import java.util.Map;
import static io.github.michdo93.openhab.OpenHABClient.headers;
import static io.github.michdo93.openhab.OpenHABClient.params;

/** openHAB Add-ons REST API – /rest/addons */
public class Addons {

    private final OpenHABClient client;

    public Addons(OpenHABClient client) { this.client = client; }

    /** GET /rest/addons */
    public Object getAddons() throws OpenHABException {
        return getAddons(null, null);
    }

    public Object getAddons(String serviceId, String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/addons", h, params("serviceId", serviceId));
    }

    /** GET /rest/addons/{addonId} */
    public Object getAddon(String addonId) throws OpenHABException {
        return getAddon(addonId, null, null);
    }

    public Object getAddon(String addonId, String serviceId, String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/addons/" + addonId, h, params("serviceId", serviceId));
    }

    /** POST /rest/addons/{addonId}/install */
    public Object installAddon(String addonId) throws OpenHABException {
        return installAddon(addonId, null);
    }

    public Object installAddon(String addonId, String serviceId) throws OpenHABException {
        return client.post("/addons/" + addonId + "/install", null, null,
                params("serviceId", serviceId));
    }

    /** DELETE /rest/addons/{addonId}/uninstall */
    public Object uninstallAddon(String addonId) throws OpenHABException {
        return uninstallAddon(addonId, null);
    }

    public Object uninstallAddon(String addonId, String serviceId) throws OpenHABException {
        return client.delete("/addons/" + addonId + "/uninstall",
                null, null, params("serviceId", serviceId));
    }

    /** GET /rest/addons/types */
    public Object getAddonTypes() throws OpenHABException {
        return getAddonTypes(null);
    }

    public Object getAddonTypes(String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/addons/types", h, null);
    }

    /** GET /rest/addons/suggestions */
    public Object getAddonSuggestions() throws OpenHABException {
        return getAddonSuggestions(null);
    }

    public Object getAddonSuggestions(String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/addons/suggestions", h, null);
    }

    /** GET /rest/addons/services */
    public Object getAddonServices() throws OpenHABException {
        return getAddonServices(null);
    }

    public Object getAddonServices(String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/addons/services", h, null);
    }
}
