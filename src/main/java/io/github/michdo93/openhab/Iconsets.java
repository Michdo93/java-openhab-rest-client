package io.github.michdo93.openhab;

import java.util.Map;
import static io.github.michdo93.openhab.OpenHABClient.headers;

/** openHAB Icon Sets REST API – /rest/iconsets */
public class Iconsets {

    private final OpenHABClient client;

    public Iconsets(OpenHABClient client) { this.client = client; }

    /** GET /rest/iconsets */
    public Object getIconsets() throws OpenHABException {
        return getIconsets(null);
    }

    public Object getIconsets(String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/iconsets", h, null);
    }
}
