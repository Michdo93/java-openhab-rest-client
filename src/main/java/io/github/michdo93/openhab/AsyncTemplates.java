package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Asynchronous variant of {@link Templates}: every method runs in the background and
 * returns a {@link CompletableFuture} (the counterpart of the Async classes in the Python library).
 */
public class AsyncTemplates {

    private final Templates sync;
    private final OpenHABClient client;

    public AsyncTemplates(OpenHABClient client) {
        this.client = client;
        this.sync = new Templates(client);
    }

    /** See {@link Templates#getTemplates}. */
    public CompletableFuture<Object> getTemplates(String language) {
        return CompletableFuture.supplyAsync(() -> sync.getTemplates(language), Background.EXECUTOR);
    }

    /** See {@link Templates#getTemplates}. */
    public CompletableFuture<Object> getTemplates() {
        return CompletableFuture.supplyAsync(() -> sync.getTemplates(), Background.EXECUTOR);
    }

    /** See {@link Templates#getTemplate}. */
    public CompletableFuture<Object> getTemplate(String templateUID, String language) {
        return CompletableFuture.supplyAsync(() -> sync.getTemplate(templateUID, language), Background.EXECUTOR);
    }

    /** See {@link Templates#getTemplate}. */
    public CompletableFuture<Object> getTemplate(String templateUID) {
        return CompletableFuture.supplyAsync(() -> sync.getTemplate(templateUID), Background.EXECUTOR);
    }
}
