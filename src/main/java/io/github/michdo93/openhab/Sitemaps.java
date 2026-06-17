package io.github.michdo93.openhab;

import java.util.Map;
import static io.github.michdo93.openhab.OpenHABClient.headers;
import static io.github.michdo93.openhab.OpenHABClient.params;

/** openHAB Sitemaps REST API – /rest/sitemaps */
public class Sitemaps {

    private final OpenHABClient client;

    public Sitemaps(OpenHABClient client) { this.client = client; }

    /** GET /rest/sitemaps */
    public Object getSitemaps() throws OpenHABException {
        return client.get("/sitemaps", headers("Accept", "application/json"), null);
    }

    /** GET /rest/sitemaps/{sitemapname} */
    public Object getSitemap(String sitemapName) throws OpenHABException {
        return getSitemap(sitemapName, null, false, null);
    }

    public Object getSitemap(String sitemapName, String type,
                              boolean jsonsupport, String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/sitemaps/" + sitemapName, h,
                params("type", type, "jsonsupport", String.valueOf(jsonsupport)));
    }

    /** GET /rest/sitemaps/{sitemapname}/{pageid} */
    public Object getSitemapPage(String sitemapName, String pageId) throws OpenHABException {
        return getSitemapPage(sitemapName, pageId, null, false, null);
    }

    public Object getSitemapPage(String sitemapName, String pageId,
                                  String subscriptionId, boolean includeHidden,
                                  String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/sitemaps/" + sitemapName + "/" + pageId, h,
                params("subscriptionid", subscriptionId,
                       "includeHidden", String.valueOf(includeHidden)));
    }

    /**
     * GET /rest/sitemaps/events/{subscriptionid}
     * Subscribe to SSE events for a sitemap subscription.
     */
    public SSEConnection getSitemapEvents(String subscriptionId) throws OpenHABException {
        return getSitemapEvents(subscriptionId, null, null);
    }

    public SSEConnection getSitemapEvents(String subscriptionId,
                                           String sitemapName,
                                           String pageId) throws OpenHABException {
        StringBuilder url = new StringBuilder(client.getBaseUrl())
                .append("/rest/sitemaps/events/").append(subscriptionId);
        String sep = "?";
        if (sitemapName != null) { url.append(sep).append("sitemap=").append(sitemapName); sep = "&"; }
        if (pageId != null)      { url.append(sep).append("pageid=").append(pageId); }
        return client.executeSSE(url.toString());
    }

    /** POST /rest/sitemaps/subscription – create a new sitemap subscription */
    public Object createSubscription() throws OpenHABException {
        return client.post("/sitemaps/subscription",
                headers("Content-Type", "application/json", "Accept", "application/json"),
                null, null);
    }

    /** PUT /rest/sitemaps/subscription/{subscriptionid}/{pageid} */
    public Object updateSubscriptionPage(String subscriptionId, String pageId) throws OpenHABException {
        return client.put("/sitemaps/subscription/" + subscriptionId + "/" + pageId,
                headers("Accept", "application/json"), null, null);
    }
}
