package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Asynchronous variant of {@link Services}: every method runs in the background and
 * returns a {@link CompletableFuture} (the counterpart of the Async classes in the Python library).
 */
public class AsyncServices {

    private final Services sync;
    private final OpenHABClient client;

    public AsyncServices(OpenHABClient client) {
        this.client = client;
        this.sync = new Services(client);
    }

    /** See {@link Services#getServices}. */
    public CompletableFuture<Object> getServices(String language) {
        return CompletableFuture.supplyAsync(() -> sync.getServices(language), Background.EXECUTOR);
    }

    /** See {@link Services#getServices}. */
    public CompletableFuture<Object> getServices() {
        return CompletableFuture.supplyAsync(() -> sync.getServices(), Background.EXECUTOR);
    }

    /** See {@link Services#getService}. */
    public CompletableFuture<Object> getService(String serviceID, String language) {
        return CompletableFuture.supplyAsync(() -> sync.getService(serviceID, language), Background.EXECUTOR);
    }

    /** See {@link Services#getService}. */
    public CompletableFuture<Object> getService(String serviceID) {
        return CompletableFuture.supplyAsync(() -> sync.getService(serviceID), Background.EXECUTOR);
    }

    /** See {@link Services#getServiceConfig}. */
    public CompletableFuture<Object> getServiceConfig(String serviceID) {
        return CompletableFuture.supplyAsync(() -> sync.getServiceConfig(serviceID), Background.EXECUTOR);
    }

    /** See {@link Services#updateServiceConfig}. */
    public CompletableFuture<Object> updateServiceConfig(String serviceID, Map<String, Object> configData, String language) {
        return CompletableFuture.supplyAsync(() -> sync.updateServiceConfig(serviceID, configData, language), Background.EXECUTOR);
    }

    /** See {@link Services#updateServiceConfig}. */
    public CompletableFuture<Object> updateServiceConfig(String serviceID, Map<String, Object> configData) {
        return CompletableFuture.supplyAsync(() -> sync.updateServiceConfig(serviceID, configData), Background.EXECUTOR);
    }

    /** See {@link Services#deleteServiceConfig}. */
    public CompletableFuture<Object> deleteServiceConfig(String serviceID) {
        return CompletableFuture.supplyAsync(() -> sync.deleteServiceConfig(serviceID), Background.EXECUTOR);
    }

    /** See {@link Services#getServiceContexts}. */
    public CompletableFuture<Object> getServiceContexts(String serviceID, String language) {
        return CompletableFuture.supplyAsync(() -> sync.getServiceContexts(serviceID, language), Background.EXECUTOR);
    }

    /** See {@link Services#getServiceContexts}. */
    public CompletableFuture<Object> getServiceContexts(String serviceID) {
        return CompletableFuture.supplyAsync(() -> sync.getServiceContexts(serviceID), Background.EXECUTOR);
    }
}
