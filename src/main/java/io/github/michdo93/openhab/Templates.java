package io.github.michdo93.openhab;

import java.util.Map;
import static io.github.michdo93.openhab.OpenHABClient.headers;

/** openHAB Rule Templates REST API – /rest/templates */
public class Templates {

    private final OpenHABClient client;

    public Templates(OpenHABClient client) { this.client = client; }

    /** GET /rest/templates */
    public Object getTemplates() throws OpenHABException {
        return getTemplates(null);
    }

    public Object getTemplates(String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/templates", h, null);
    }

    /** GET /rest/templates/{templateUID} */
    public Object getTemplate(String templateUID) throws OpenHABException {
        return getTemplate(templateUID, null);
    }

    public Object getTemplate(String templateUID, String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/templates/" + templateUID, h, null);
    }
}
