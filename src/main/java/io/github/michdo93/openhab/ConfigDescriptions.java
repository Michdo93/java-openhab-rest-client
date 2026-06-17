package io.github.michdo93.openhab;

import java.util.Map;
import static io.github.michdo93.openhab.OpenHABClient.headers;
import static io.github.michdo93.openhab.OpenHABClient.params;

/** openHAB Config Descriptions REST API – /rest/config-descriptions */
public class ConfigDescriptions {

    private final OpenHABClient client;

    public ConfigDescriptions(OpenHABClient client) { this.client = client; }

    /** GET /rest/config-descriptions */
    public Object getConfigDescriptions() throws OpenHABException {
        return getConfigDescriptions(null, null);
    }

    public Object getConfigDescriptions(String scheme, String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/config-descriptions", h, params("scheme", scheme));
    }

    /** GET /rest/config-descriptions/{uri} */
    public Object getConfigDescription(String uri) throws OpenHABException {
        return getConfigDescription(uri, null);
    }

    public Object getConfigDescription(String uri, String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        // URI must be passed URL-encoded in the path
        return client.get("/config-descriptions/" + java.net.URLEncoder.encode(uri, java.nio.charset.StandardCharsets.UTF_8), h, null);
    }
}
