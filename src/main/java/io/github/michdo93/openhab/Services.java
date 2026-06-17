package io.github.michdo93.openhab;

import java.util.Map;
import static io.github.michdo93.openhab.OpenHABClient.headers;
import static io.github.michdo93.openhab.OpenHABClient.params;

/** openHAB Services REST API – /rest/services */
public class Services {

    private final OpenHABClient client;

    public Services(OpenHABClient client) { this.client = client; }

    /** GET /rest/services */
    public Object getServices() throws OpenHABException {
        return getServices(null);
    }

    public Object getServices(String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/services", h, null);
    }

    /** GET /rest/services/{serviceId} */
    public Object getService(String serviceId) throws OpenHABException {
        return getService(serviceId, null);
    }

    public Object getService(String serviceId, String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/services/" + serviceId, h, null);
    }

    /** GET /rest/services/{serviceId}/config */
    public Object getServiceConfig(String serviceId) throws OpenHABException {
        return client.get("/services/" + serviceId + "/config",
                headers("Accept", "application/json"), null);
    }

    /**
     * PUT /rest/services/{serviceId}/config
     * Update the configuration of a service.
     */
    public Object updateServiceConfig(String serviceId, String configJson) throws OpenHABException {
        return client.put("/services/" + serviceId + "/config",
                headers("Content-Type", "application/json", "Accept", "application/json"),
                configJson, null);
    }

    /** DELETE /rest/services/{serviceId}/config – reset to default */
    public Object deleteServiceConfig(String serviceId) throws OpenHABException {
        return client.delete("/services/" + serviceId + "/config");
    }

    /** GET /rest/services/{serviceId}/contexts */
    public Object getServiceContexts(String serviceId) throws OpenHABException {
        return getServiceContexts(serviceId, null);
    }

    public Object getServiceContexts(String serviceId, String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/services/" + serviceId + "/contexts", h, null);
    }

    /** GET /rest/services/{serviceId}/contexts/{contextId}/config */
    public Object getServiceContextConfig(String serviceId, String contextId) throws OpenHABException {
        return client.get("/services/" + serviceId + "/contexts/" + contextId + "/config",
                headers("Accept", "application/json"), null);
    }

    /** PUT /rest/services/{serviceId}/contexts/{contextId}/config */
    public Object updateServiceContextConfig(String serviceId, String contextId,
                                              String configJson) throws OpenHABException {
        return client.put("/services/" + serviceId + "/contexts/" + contextId + "/config",
                headers("Content-Type", "application/json", "Accept", "application/json"),
                configJson, null);
    }

    /** DELETE /rest/services/{serviceId}/contexts/{contextId}/config */
    public Object deleteServiceContextConfig(String serviceId, String contextId) throws OpenHABException {
        return client.delete("/services/" + serviceId + "/contexts/" + contextId + "/config");
    }
}
