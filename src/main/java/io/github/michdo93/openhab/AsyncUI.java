package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Asynchronous variant of {@link UI}: every method runs in the background and
 * returns a {@link CompletableFuture} (the counterpart of the Async classes in the Python library).
 */
public class AsyncUI {

    private final UI sync;
    private final OpenHABClient client;

    public AsyncUI(OpenHABClient client) {
        this.client = client;
        this.sync = new UI(client);
    }

    /** See {@link UI#getUIComponents}. */
    public CompletableFuture<Object> getUIComponents(String namespace, Boolean summary) {
        return CompletableFuture.supplyAsync(() -> sync.getUIComponents(namespace, summary), Background.EXECUTOR);
    }

    /** See {@link UI#getUIComponents}. */
    public CompletableFuture<Object> getUIComponents(String namespace) {
        return CompletableFuture.supplyAsync(() -> sync.getUIComponents(namespace), Background.EXECUTOR);
    }

    /** See {@link UI#addUIComponent}. */
    public CompletableFuture<Object> addUIComponent(String namespace, Object componentData) {
        return CompletableFuture.supplyAsync(() -> sync.addUIComponent(namespace, componentData), Background.EXECUTOR);
    }

    /** See {@link UI#getUIComponent}. */
    public CompletableFuture<Object> getUIComponent(String namespace, String componentUID) {
        return CompletableFuture.supplyAsync(() -> sync.getUIComponent(namespace, componentUID), Background.EXECUTOR);
    }

    /** See {@link UI#updateUIComponent}. */
    public CompletableFuture<Object> updateUIComponent(String namespace, String componentUID, Object componentData) {
        return CompletableFuture.supplyAsync(() -> sync.updateUIComponent(namespace, componentUID, componentData), Background.EXECUTOR);
    }

    /** See {@link UI#deleteUIComponent}. */
    public CompletableFuture<Object> deleteUIComponent(String namespace, String componentUID) {
        return CompletableFuture.supplyAsync(() -> sync.deleteUIComponent(namespace, componentUID), Background.EXECUTOR);
    }

    /** See {@link UI#getUITiles}. */
    public CompletableFuture<Object> getUITiles() {
        return CompletableFuture.supplyAsync(() -> sync.getUITiles(), Background.EXECUTOR);
    }
}
