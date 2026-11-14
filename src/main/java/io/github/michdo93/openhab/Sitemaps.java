package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;

/**
 * <p>Generated from Sitemaps.py of python-openhab-rest-client (tools/py2java.py).
 */
@SuppressWarnings({"unused", "unchecked"})
public class Sitemaps {

    private final OpenHABClient client;

    /**
     * Initializes the Sitemaps class with an OpenHABClient object.
     *
     * @param client an instance of OpenHABClient that is used for REST-API communication
     */
    public Sitemaps(OpenHABClient client) {
        this.client = client;
    }

    /**
     * Opens a sitemap SSE stream; returns the streaming response or {"error": ...}.
     */
    private SSEConnection _openEventStream(String path, Map<String, Object> params, Map<String, Object> errors) {
        Object statusCode = null;
        try {
            return this.client.executeSSE(path, null, Py.m(params));
        } catch (OpenHABHTTPError err) {
            statusCode = err.status;
            if (Py.contains(errors, statusCode)) {
                return Py.stream(Py.dict("error", Py.get(errors, statusCode)));
            }
            return Py.stream(Py.dict("error", ("HTTP error " + Py.str(statusCode) + ": " + Py.str(Py.str(err)))));
        } catch (OpenHABRequestException err) {
            return Py.stream(Py.dict("error", ("Request error: " + Py.str(Py.str(err)))));
        }
    }

    /**
     * Get all available sitemaps.
     *
     * @return A list of sitemaps (JSON).
     */
    public Object getSitemaps() {
        Object response = null, status_code = null;
        try {
            response = this.client.get("/sitemaps", Py.m(Py.dict("Accept", "application/json")), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (!Py.eq(status_code, 200)) {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Get sitemap by name.
     *
     * @param sitemapName: The name of the sitemap to retrieve.
     * @param type: Optional query parameter for type.
     * @param jsonCallback: Optional query parameter for JSON callback.
     * @param includeHidden: Whether hidden widgets should be included.
     * @param language: Optional language setting (as header).
     *
     * @return The sitemap object (JSON).
     */
    public Object getSitemap(String sitemapName, String type, String jsonCallback, Boolean includeHidden, String language) {
        if (includeHidden == null) {
            includeHidden = false;
        }
        Object includeHidden_ = includeHidden;
        Object response = null, status_code = null;
        if (Py.truthy(includeHidden_)) {
            includeHidden_ = "true";
        } else {
            includeHidden_ = "false";
        }
        try {
            response = this.client.get(("/sitemaps/" + Py.str(sitemapName)), Py.m((Py.truthy(language) ? (Object) Py.dict("Accept-Language", language) : (Object) Py.dict())), Py.m(Py.dict("type", type, "jsoncallback", jsonCallback, "includeHidden", includeHidden_)));
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (!Py.eq(status_code, 200)) {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #getSitemap(String, String, String, Boolean, String)} with default values for the remaining parameters. */
    public Object getSitemap(String sitemapName) {
        return getSitemap(sitemapName, null, null, null, null);
    }

    /** Like {@link #getSitemap(String, String, String, Boolean, String)} with default values for the remaining parameters. */
    public Object getSitemap(String sitemapName, String type) {
        return getSitemap(sitemapName, type, null, null, null);
    }

    /** Like {@link #getSitemap(String, String, String, Boolean, String)} with default values for the remaining parameters. */
    public Object getSitemap(String sitemapName, String type, String jsonCallback) {
        return getSitemap(sitemapName, type, jsonCallback, null, null);
    }

    /** Like {@link #getSitemap(String, String, String, Boolean, String)} with default values for the remaining parameters. */
    public Object getSitemap(String sitemapName, String type, String jsonCallback, Boolean includeHidden) {
        return getSitemap(sitemapName, type, jsonCallback, includeHidden, null);
    }

    /**
     * Like {@link #getSitemap(String, String, String, Boolean, String)}, the optional parameters given by name,
     * e.g. {@code Map.of("type", …)}. Allowed: type, jsonCallback, includeHidden, language.
     */
    public Object getSitemap(String sitemapName, Map<String, ?> options) {
        Py.checkOptions(options, "getSitemap", "type", "jsonCallback", "includeHidden", "language");
        return getSitemap(sitemapName, Py.opt(options, "type", String.class), Py.opt(options, "jsonCallback", String.class), Py.opt(options, "includeHidden", Boolean.class), Py.opt(options, "language", String.class));
    }

    /**
     * Polls the data for one page of a sitemap.
     *
     * @param sitemapName: The name of the sitemap.
     * @param pageID: The ID of the page.
     * @param subscriptionID: Optional query parameter for the subscription ID.
     * @param includeHidden: Whether hidden widgets should be included.
     * @param language: Optional language setting (as header).
     *
     * @return The sitemap page (JSON).
     */
    public Object getSitemapPage(String sitemapName, String pageID, String subscriptionID, Boolean includeHidden, String language) {
        if (includeHidden == null) {
            includeHidden = false;
        }
        Object includeHidden_ = includeHidden;
        Object response = null, status_code = null;
        if (Py.truthy(includeHidden_)) {
            includeHidden_ = "true";
        } else {
            includeHidden_ = "false";
        }
        try {
            response = this.client.get(("/sitemaps/" + Py.str(sitemapName) + "/" + Py.str(pageID)), Py.m((Py.truthy(language) ? (Object) Py.dict("Accept-Language", language) : (Object) Py.dict())), Py.m(Py.dict("subscriptionid", subscriptionID, "includeHidden", includeHidden_)));
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 400)) {
                return Py.dict("error", "Invalid subscription id has been provided.");
            } else if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Sitemap with requested name does not exist or page does not exist, or page refers to a non-linkable widget.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Sitemap with requested name does not exist or page does not exist, or page refers to a non-linkable widget.");
        } else if (Py.eq(status_code, 400)) {
            return Py.dict("error", "Invalid subscription id has been provided.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #getSitemapPage(String, String, String, Boolean, String)} with default values for the remaining parameters. */
    public Object getSitemapPage(String sitemapName, String pageID) {
        return getSitemapPage(sitemapName, pageID, null, null, null);
    }

    /** Like {@link #getSitemapPage(String, String, String, Boolean, String)} with default values for the remaining parameters. */
    public Object getSitemapPage(String sitemapName, String pageID, String subscriptionID) {
        return getSitemapPage(sitemapName, pageID, subscriptionID, null, null);
    }

    /** Like {@link #getSitemapPage(String, String, String, Boolean, String)} with default values for the remaining parameters. */
    public Object getSitemapPage(String sitemapName, String pageID, String subscriptionID, Boolean includeHidden) {
        return getSitemapPage(sitemapName, pageID, subscriptionID, includeHidden, null);
    }

    /**
     * Like {@link #getSitemapPage(String, String, String, Boolean, String)}, the optional parameters given by name,
     * e.g. {@code Map.of("subscriptionID", …)}. Allowed: subscriptionID, includeHidden, language.
     */
    public Object getSitemapPage(String sitemapName, String pageID, Map<String, ?> options) {
        Py.checkOptions(options, "getSitemapPage", "subscriptionID", "includeHidden", "language");
        return getSitemapPage(sitemapName, pageID, Py.opt(options, "subscriptionID", String.class), Py.opt(options, "includeHidden", Boolean.class), Py.opt(options, "language", String.class));
    }

    /**
     * Polls the data for a whole sitemap. Not recommended due to potentially high traffic.
     *
     * @param sitemapName: The name of the sitemap.
     * @param subscriptionID: Optional query parameter for the subscription ID.
     * @param includeHidden: Whether hidden widgets should be included.
     * @param language: Optional language setting (as header).
     *
     * @return The complete sitemap (JSON).
     */
    public Object getFullSitemap(String sitemapName, String subscriptionID, Boolean includeHidden, String language) {
        if (includeHidden == null) {
            includeHidden = false;
        }
        Object includeHidden_ = includeHidden;
        Object response = null, status_code = null;
        if (Py.truthy(includeHidden_)) {
            includeHidden_ = "true";
        } else {
            includeHidden_ = "false";
        }
        try {
            response = this.client.get(("/sitemaps/" + Py.str(sitemapName) + "/*"), Py.m((Py.truthy(language) ? (Object) Py.dict("Accept-Language", language) : (Object) Py.dict())), Py.m(Py.dict("subscriptionid", subscriptionID, "includeHidden", includeHidden_)));
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 400)) {
                return Py.dict("error", "Invalid subscription id has been provided.");
            } else if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Sitemap with requested name does not exist.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Sitemap with requested name does not exist.");
        } else if (Py.eq(status_code, 400)) {
            return Py.dict("error", "Invalid subscription id has been provided.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #getFullSitemap(String, String, Boolean, String)} with default values for the remaining parameters. */
    public Object getFullSitemap(String sitemapName) {
        return getFullSitemap(sitemapName, null, null, null);
    }

    /** Like {@link #getFullSitemap(String, String, Boolean, String)} with default values for the remaining parameters. */
    public Object getFullSitemap(String sitemapName, String subscriptionID) {
        return getFullSitemap(sitemapName, subscriptionID, null, null);
    }

    /** Like {@link #getFullSitemap(String, String, Boolean, String)} with default values for the remaining parameters. */
    public Object getFullSitemap(String sitemapName, String subscriptionID, Boolean includeHidden) {
        return getFullSitemap(sitemapName, subscriptionID, includeHidden, null);
    }

    /**
     * Like {@link #getFullSitemap(String, String, Boolean, String)}, the optional parameters given by name,
     * e.g. {@code Map.of("subscriptionID", …)}. Allowed: subscriptionID, includeHidden, language.
     */
    public Object getFullSitemap(String sitemapName, Map<String, ?> options) {
        Py.checkOptions(options, "getFullSitemap", "subscriptionID", "includeHidden", "language");
        return getFullSitemap(sitemapName, Py.opt(options, "subscriptionID", String.class), Py.opt(options, "includeHidden", Boolean.class), Py.opt(options, "language", String.class));
    }

    /**
     * Opens the event stream (SSE) of a sitemap subscription for one page.
     *
     * @param subscriptionID: The ID of the subscription (see subscribeToSitemapEvents()).
     * @param sitemapName: The name of the sitemap.
     * @param pageID: The ID of the page (the sitemap name for the home page).
     *
     * @return A SSE stream (requests.Response, read it with iterSSEEvents()) or {"error": ...}.
     */
    public SSEConnection getSitemapEvents(String subscriptionID, String sitemapName, String pageID) {
        return this._openEventStream(("/rest/sitemaps/events/" + Py.str(subscriptionID)), Py.m(Py.dict("sitemap", sitemapName, "pageid", pageID)), Py.m(Py.dictAny(400, "Missing sitemap or page parameter, or page not linked successfully to the subscription.", 404, "Subscription not found.")));
    }

    /** Like {@link #getSitemapEvents(String, String, String)} with default values for the remaining parameters. */
    public SSEConnection getSitemapEvents(String subscriptionID) {
        return getSitemapEvents(subscriptionID, null, null);
    }

    /** Like {@link #getSitemapEvents(String, String, String)} with default values for the remaining parameters. */
    public SSEConnection getSitemapEvents(String subscriptionID, String sitemapName) {
        return getSitemapEvents(subscriptionID, sitemapName, null);
    }

    /**
     * Like {@link #getSitemapEvents(String, String, String)}, the optional parameters given by name,
     * e.g. {@code Map.of("sitemapName", …)}. Allowed: sitemapName, pageID.
     */
    public SSEConnection getSitemapEvents(String subscriptionID, Map<String, ?> options) {
        Py.checkOptions(options, "getSitemapEvents", "sitemapName", "pageID");
        return getSitemapEvents(subscriptionID, Py.opt(options, "sitemapName", String.class), Py.opt(options, "pageID", String.class));
    }

    /**
     * Opens the event stream (SSE) of a sitemap subscription for the whole sitemap.
     * Not recommended due to potentially high traffic.
     *
     * @param subscriptionID: The ID of the subscription.
     * @param sitemapName: The name of the sitemap.
     *
     * @return A SSE stream (requests.Response) or {"error": ...}.
     */
    public SSEConnection getFullSitemapEvents(String subscriptionID, String sitemapName) {
        return this._openEventStream(("/rest/sitemaps/events/" + Py.str(subscriptionID) + "/*"), Py.m(Py.dict("sitemap", sitemapName)), Py.m(Py.dictAny(400, "Missing sitemap parameter, or sitemap not linked successfully to the subscription.", 404, "Subscription not found.")));
    }

    /** Like {@link #getFullSitemapEvents(String, String)} with default values for the remaining parameters. */
    public SSEConnection getFullSitemapEvents(String subscriptionID) {
        return getFullSitemapEvents(subscriptionID, null);
    }

    /**
     * Creates a sitemap event subscription.
     *
     * @return The response to the subscription request (JSON).
     */
    public Object subscribeToSitemapEvents() {
        Object headers = null, location = null, response = null, status_code = null, value = null;
        try {
            response = this.client.post("/sitemaps/events/subscribe", null, null, null);
            location = null;
            if (Py.isDict(response)) {
                location = Py.getOr(response, "location", null);
                if (!Py.truthy(location)) {
                    headers = Py.or(Py.getOr(Py.or(Py.getOr(response, "context", null), Py.dict()), "headers", null), Py.dict());
                    value = Py.getOr(headers, "Location", null);
                    location = (Py.truthy(Py.and(Py.isList(value), value)) ? (Object) Py.get(value, 0) : (Object) value);
                }
            }
            if (Py.truthy(location)) {
                return Py.dict("message", "Subscription created.", "location", location, "subscriptionID", Py.get(Py.split(Py.rstrip(location, "/"), "/"), -1));
            }
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 503)) {
                return Py.dict("error", "Subscriptions limit reached.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 201)) {
            return Py.dict("message", "Subscription created.");
        } else if (Py.eq(status_code, 503)) {
            return Py.dict("error", "Subscriptions limit reached.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }
}
