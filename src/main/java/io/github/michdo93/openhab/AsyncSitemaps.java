package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Asynchronous variant of {@link Sitemaps}: every method runs in the background and
 * returns a {@link CompletableFuture} (the counterpart of the Async classes in the Python library).
 */
public class AsyncSitemaps {

    private final Sitemaps sync;
    private final OpenHABClient client;

    public AsyncSitemaps(OpenHABClient client) {
        this.client = client;
        this.sync = new Sitemaps(client);
    }

    /** See {@link Sitemaps#getSitemaps}. */
    public CompletableFuture<Object> getSitemaps() {
        return CompletableFuture.supplyAsync(() -> sync.getSitemaps(), Background.EXECUTOR);
    }

    /** See {@link Sitemaps#getSitemap}. */
    public CompletableFuture<Object> getSitemap(String sitemapName, String type, String jsonCallback, Boolean includeHidden, String language) {
        return CompletableFuture.supplyAsync(() -> sync.getSitemap(sitemapName, type, jsonCallback, includeHidden, language), Background.EXECUTOR);
    }

    /** See {@link Sitemaps#getSitemap}. */
    public CompletableFuture<Object> getSitemap(String sitemapName) {
        return CompletableFuture.supplyAsync(() -> sync.getSitemap(sitemapName), Background.EXECUTOR);
    }

    /** See {@link Sitemaps#getSitemap}. */
    public CompletableFuture<Object> getSitemap(String sitemapName, String type) {
        return CompletableFuture.supplyAsync(() -> sync.getSitemap(sitemapName, type), Background.EXECUTOR);
    }

    /** See {@link Sitemaps#getSitemap}. */
    public CompletableFuture<Object> getSitemap(String sitemapName, String type, String jsonCallback) {
        return CompletableFuture.supplyAsync(() -> sync.getSitemap(sitemapName, type, jsonCallback), Background.EXECUTOR);
    }

    /** See {@link Sitemaps#getSitemap}. */
    public CompletableFuture<Object> getSitemap(String sitemapName, String type, String jsonCallback, Boolean includeHidden) {
        return CompletableFuture.supplyAsync(() -> sync.getSitemap(sitemapName, type, jsonCallback, includeHidden), Background.EXECUTOR);
    }

    /** See {@link Sitemaps#getSitemap}. */
    public CompletableFuture<Object> getSitemap(String sitemapName, Map<String, ?> options) {
        return CompletableFuture.supplyAsync(() -> sync.getSitemap(sitemapName, options), Background.EXECUTOR);
    }

    /** See {@link Sitemaps#getSitemapPage}. */
    public CompletableFuture<Object> getSitemapPage(String sitemapName, String pageID, String subscriptionID, Boolean includeHidden, String language) {
        return CompletableFuture.supplyAsync(() -> sync.getSitemapPage(sitemapName, pageID, subscriptionID, includeHidden, language), Background.EXECUTOR);
    }

    /** See {@link Sitemaps#getSitemapPage}. */
    public CompletableFuture<Object> getSitemapPage(String sitemapName, String pageID) {
        return CompletableFuture.supplyAsync(() -> sync.getSitemapPage(sitemapName, pageID), Background.EXECUTOR);
    }

    /** See {@link Sitemaps#getSitemapPage}. */
    public CompletableFuture<Object> getSitemapPage(String sitemapName, String pageID, String subscriptionID) {
        return CompletableFuture.supplyAsync(() -> sync.getSitemapPage(sitemapName, pageID, subscriptionID), Background.EXECUTOR);
    }

    /** See {@link Sitemaps#getSitemapPage}. */
    public CompletableFuture<Object> getSitemapPage(String sitemapName, String pageID, String subscriptionID, Boolean includeHidden) {
        return CompletableFuture.supplyAsync(() -> sync.getSitemapPage(sitemapName, pageID, subscriptionID, includeHidden), Background.EXECUTOR);
    }

    /** See {@link Sitemaps#getSitemapPage}. */
    public CompletableFuture<Object> getSitemapPage(String sitemapName, String pageID, Map<String, ?> options) {
        return CompletableFuture.supplyAsync(() -> sync.getSitemapPage(sitemapName, pageID, options), Background.EXECUTOR);
    }

    /** See {@link Sitemaps#getFullSitemap}. */
    public CompletableFuture<Object> getFullSitemap(String sitemapName, String subscriptionID, Boolean includeHidden, String language) {
        return CompletableFuture.supplyAsync(() -> sync.getFullSitemap(sitemapName, subscriptionID, includeHidden, language), Background.EXECUTOR);
    }

    /** See {@link Sitemaps#getFullSitemap}. */
    public CompletableFuture<Object> getFullSitemap(String sitemapName) {
        return CompletableFuture.supplyAsync(() -> sync.getFullSitemap(sitemapName), Background.EXECUTOR);
    }

    /** See {@link Sitemaps#getFullSitemap}. */
    public CompletableFuture<Object> getFullSitemap(String sitemapName, String subscriptionID) {
        return CompletableFuture.supplyAsync(() -> sync.getFullSitemap(sitemapName, subscriptionID), Background.EXECUTOR);
    }

    /** See {@link Sitemaps#getFullSitemap}. */
    public CompletableFuture<Object> getFullSitemap(String sitemapName, String subscriptionID, Boolean includeHidden) {
        return CompletableFuture.supplyAsync(() -> sync.getFullSitemap(sitemapName, subscriptionID, includeHidden), Background.EXECUTOR);
    }

    /** See {@link Sitemaps#getFullSitemap}. */
    public CompletableFuture<Object> getFullSitemap(String sitemapName, Map<String, ?> options) {
        return CompletableFuture.supplyAsync(() -> sync.getFullSitemap(sitemapName, options), Background.EXECUTOR);
    }

    /** See {@link Sitemaps#getSitemapEvents}. */
    public CompletableFuture<SSEConnection> getSitemapEvents(String subscriptionID, String sitemapName, String pageID) {
        return CompletableFuture.supplyAsync(() -> sync.getSitemapEvents(subscriptionID, sitemapName, pageID), Background.EXECUTOR);
    }

    /** See {@link Sitemaps#getSitemapEvents}. */
    public CompletableFuture<SSEConnection> getSitemapEvents(String subscriptionID) {
        return CompletableFuture.supplyAsync(() -> sync.getSitemapEvents(subscriptionID), Background.EXECUTOR);
    }

    /** See {@link Sitemaps#getSitemapEvents}. */
    public CompletableFuture<SSEConnection> getSitemapEvents(String subscriptionID, String sitemapName) {
        return CompletableFuture.supplyAsync(() -> sync.getSitemapEvents(subscriptionID, sitemapName), Background.EXECUTOR);
    }

    /** See {@link Sitemaps#getSitemapEvents}. */
    public CompletableFuture<SSEConnection> getSitemapEvents(String subscriptionID, Map<String, ?> options) {
        return CompletableFuture.supplyAsync(() -> sync.getSitemapEvents(subscriptionID, options), Background.EXECUTOR);
    }

    /** See {@link Sitemaps#getFullSitemapEvents}. */
    public CompletableFuture<SSEConnection> getFullSitemapEvents(String subscriptionID, String sitemapName) {
        return CompletableFuture.supplyAsync(() -> sync.getFullSitemapEvents(subscriptionID, sitemapName), Background.EXECUTOR);
    }

    /** See {@link Sitemaps#getFullSitemapEvents}. */
    public CompletableFuture<SSEConnection> getFullSitemapEvents(String subscriptionID) {
        return CompletableFuture.supplyAsync(() -> sync.getFullSitemapEvents(subscriptionID), Background.EXECUTOR);
    }

    /** See {@link Sitemaps#subscribeToSitemapEvents}. */
    public CompletableFuture<Object> subscribeToSitemapEvents() {
        return CompletableFuture.supplyAsync(() -> sync.subscribeToSitemapEvents(), Background.EXECUTOR);
    }
}
