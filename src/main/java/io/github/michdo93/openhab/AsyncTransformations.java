package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Asynchronous variant of {@link Transformations}: every method runs in the background and
 * returns a {@link CompletableFuture} (the counterpart of the Async classes in the Python library).
 */
public class AsyncTransformations {

    private final Transformations sync;
    private final OpenHABClient client;

    public AsyncTransformations(OpenHABClient client) {
        this.client = client;
        this.sync = new Transformations(client);
    }

    /** See {@link Transformations#getTransformations}. */
    public CompletableFuture<Object> getTransformations() {
        return CompletableFuture.supplyAsync(() -> sync.getTransformations(), Background.EXECUTOR);
    }

    /** See {@link Transformations#getTransformation}. */
    public CompletableFuture<Object> getTransformation(String transformationUID) {
        return CompletableFuture.supplyAsync(() -> sync.getTransformation(transformationUID), Background.EXECUTOR);
    }

    /** See {@link Transformations#updateTransformation}. */
    public CompletableFuture<Object> updateTransformation(String transformationUID, Object transformationData) {
        return CompletableFuture.supplyAsync(() -> sync.updateTransformation(transformationUID, transformationData), Background.EXECUTOR);
    }

    /** See {@link Transformations#deleteTransformation}. */
    public CompletableFuture<Object> deleteTransformation(String transformationUID) {
        return CompletableFuture.supplyAsync(() -> sync.deleteTransformation(transformationUID), Background.EXECUTOR);
    }

    /** See {@link Transformations#getTransformationServices}. */
    public CompletableFuture<Object> getTransformationServices() {
        return CompletableFuture.supplyAsync(() -> sync.getTransformationServices(), Background.EXECUTOR);
    }
}
