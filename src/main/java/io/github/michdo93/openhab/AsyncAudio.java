package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Asynchronous variant of {@link Audio}: every method runs in the background and
 * returns a {@link CompletableFuture} (the counterpart of the Async classes in the Python library).
 */
public class AsyncAudio {

    private final Audio sync;
    private final OpenHABClient client;

    public AsyncAudio(OpenHABClient client) {
        this.client = client;
        this.sync = new Audio(client);
    }

    /** See {@link Audio#getDefaultSink}. */
    public CompletableFuture<Object> getDefaultSink(String language) {
        return CompletableFuture.supplyAsync(() -> sync.getDefaultSink(language), Background.EXECUTOR);
    }

    /** See {@link Audio#getDefaultSink}. */
    public CompletableFuture<Object> getDefaultSink() {
        return CompletableFuture.supplyAsync(() -> sync.getDefaultSink(), Background.EXECUTOR);
    }

    /** See {@link Audio#getDefaultSource}. */
    public CompletableFuture<Object> getDefaultSource(String language) {
        return CompletableFuture.supplyAsync(() -> sync.getDefaultSource(language), Background.EXECUTOR);
    }

    /** See {@link Audio#getDefaultSource}. */
    public CompletableFuture<Object> getDefaultSource() {
        return CompletableFuture.supplyAsync(() -> sync.getDefaultSource(), Background.EXECUTOR);
    }

    /** See {@link Audio#getSinks}. */
    public CompletableFuture<Object> getSinks(String language) {
        return CompletableFuture.supplyAsync(() -> sync.getSinks(language), Background.EXECUTOR);
    }

    /** See {@link Audio#getSinks}. */
    public CompletableFuture<Object> getSinks() {
        return CompletableFuture.supplyAsync(() -> sync.getSinks(), Background.EXECUTOR);
    }

    /** See {@link Audio#getSources}. */
    public CompletableFuture<Object> getSources(String language) {
        return CompletableFuture.supplyAsync(() -> sync.getSources(language), Background.EXECUTOR);
    }

    /** See {@link Audio#getSources}. */
    public CompletableFuture<Object> getSources() {
        return CompletableFuture.supplyAsync(() -> sync.getSources(), Background.EXECUTOR);
    }
}
