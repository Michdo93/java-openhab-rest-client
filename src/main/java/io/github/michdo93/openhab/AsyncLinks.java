package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Asynchronous variant of {@link Links}: every method runs in the background and
 * returns a {@link CompletableFuture} (the counterpart of the Async classes in the Python library).
 */
public class AsyncLinks {

    private final Links sync;
    private final OpenHABClient client;

    public AsyncLinks(OpenHABClient client) {
        this.client = client;
        this.sync = new Links(client);
    }

    /** See {@link Links#getLinks}. */
    public CompletableFuture<Object> getLinks(String channelUID, String itemName) {
        return CompletableFuture.supplyAsync(() -> sync.getLinks(channelUID, itemName), Background.EXECUTOR);
    }

    /** See {@link Links#getLinks}. */
    public CompletableFuture<Object> getLinks() {
        return CompletableFuture.supplyAsync(() -> sync.getLinks(), Background.EXECUTOR);
    }

    /** See {@link Links#getLinks}. */
    public CompletableFuture<Object> getLinks(String channelUID) {
        return CompletableFuture.supplyAsync(() -> sync.getLinks(channelUID), Background.EXECUTOR);
    }

    /** See {@link Links#getLinks}. */
    public CompletableFuture<Object> getLinks(Map<String, ?> options) {
        return CompletableFuture.supplyAsync(() -> sync.getLinks(options), Background.EXECUTOR);
    }

    /** See {@link Links#getLink}. */
    public CompletableFuture<Object> getLink(String itemName, String channelUID) {
        return CompletableFuture.supplyAsync(() -> sync.getLink(itemName, channelUID), Background.EXECUTOR);
    }

    /** See {@link Links#linkItemToChannel}. */
    public CompletableFuture<Object> linkItemToChannel(String itemName, String channelUID, Map<String, Object> configuration) {
        return CompletableFuture.supplyAsync(() -> sync.linkItemToChannel(itemName, channelUID, configuration), Background.EXECUTOR);
    }

    /** See {@link Links#unlinkItemFromChannel}. */
    public CompletableFuture<Object> unlinkItemFromChannel(String itemName, String channelUID) {
        return CompletableFuture.supplyAsync(() -> sync.unlinkItemFromChannel(itemName, channelUID), Background.EXECUTOR);
    }

    /** See {@link Links#deleteAllLinks}. */
    public CompletableFuture<Object> deleteAllLinks(String object) {
        return CompletableFuture.supplyAsync(() -> sync.deleteAllLinks(object), Background.EXECUTOR);
    }

    /** See {@link Links#getOrphanLinks}. */
    public CompletableFuture<Object> getOrphanLinks() {
        return CompletableFuture.supplyAsync(() -> sync.getOrphanLinks(), Background.EXECUTOR);
    }

    /** See {@link Links#purgeUnusedLinks}. */
    public CompletableFuture<Object> purgeUnusedLinks() {
        return CompletableFuture.supplyAsync(() -> sync.purgeUnusedLinks(), Background.EXECUTOR);
    }
}
