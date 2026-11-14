package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Asynchronous variant of {@link Tags}: every method runs in the background and
 * returns a {@link CompletableFuture} (the counterpart of the Async classes in the Python library).
 */
public class AsyncTags {

    private final Tags sync;
    private final OpenHABClient client;

    public AsyncTags(OpenHABClient client) {
        this.client = client;
        this.sync = new Tags(client);
    }

    /** See {@link Tags#getTags}. */
    public CompletableFuture<Object> getTags(String language) {
        return CompletableFuture.supplyAsync(() -> sync.getTags(language), Background.EXECUTOR);
    }

    /** See {@link Tags#getTags}. */
    public CompletableFuture<Object> getTags() {
        return CompletableFuture.supplyAsync(() -> sync.getTags(), Background.EXECUTOR);
    }

    /** See {@link Tags#createTag}. */
    public CompletableFuture<Object> createTag(Object tagData, String language) {
        return CompletableFuture.supplyAsync(() -> sync.createTag(tagData, language), Background.EXECUTOR);
    }

    /** See {@link Tags#createTag}. */
    public CompletableFuture<Object> createTag(Object tagData) {
        return CompletableFuture.supplyAsync(() -> sync.createTag(tagData), Background.EXECUTOR);
    }

    /** See {@link Tags#getTag}. */
    public CompletableFuture<Object> getTag(String tagID, String language) {
        return CompletableFuture.supplyAsync(() -> sync.getTag(tagID, language), Background.EXECUTOR);
    }

    /** See {@link Tags#getTag}. */
    public CompletableFuture<Object> getTag(String tagID) {
        return CompletableFuture.supplyAsync(() -> sync.getTag(tagID), Background.EXECUTOR);
    }

    /** See {@link Tags#updateTag}. */
    public CompletableFuture<Object> updateTag(String tagID, Object tagData, String language) {
        return CompletableFuture.supplyAsync(() -> sync.updateTag(tagID, tagData, language), Background.EXECUTOR);
    }

    /** See {@link Tags#updateTag}. */
    public CompletableFuture<Object> updateTag(String tagID, Object tagData) {
        return CompletableFuture.supplyAsync(() -> sync.updateTag(tagID, tagData), Background.EXECUTOR);
    }

    /** See {@link Tags#deleteTag}. */
    public CompletableFuture<Object> deleteTag(String tagID, String language) {
        return CompletableFuture.supplyAsync(() -> sync.deleteTag(tagID, language), Background.EXECUTOR);
    }

    /** See {@link Tags#deleteTag}. */
    public CompletableFuture<Object> deleteTag(String tagID) {
        return CompletableFuture.supplyAsync(() -> sync.deleteTag(tagID), Background.EXECUTOR);
    }
}
