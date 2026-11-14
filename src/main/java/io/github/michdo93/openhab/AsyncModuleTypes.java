package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Asynchronous variant of {@link ModuleTypes}: every method runs in the background and
 * returns a {@link CompletableFuture} (the counterpart of the Async classes in the Python library).
 */
public class AsyncModuleTypes {

    private final ModuleTypes sync;
    private final OpenHABClient client;

    public AsyncModuleTypes(OpenHABClient client) {
        this.client = client;
        this.sync = new ModuleTypes(client);
    }

    /** See {@link ModuleTypes#getModuleTypes}. */
    public CompletableFuture<Object> getModuleTypes(Object tags, String typeFilter, String language) {
        return CompletableFuture.supplyAsync(() -> sync.getModuleTypes(tags, typeFilter, language), Background.EXECUTOR);
    }

    /** See {@link ModuleTypes#getModuleTypes}. */
    public CompletableFuture<Object> getModuleTypes() {
        return CompletableFuture.supplyAsync(() -> sync.getModuleTypes(), Background.EXECUTOR);
    }

    /** See {@link ModuleTypes#getModuleTypes}. */
    public CompletableFuture<Object> getModuleTypes(Object tags) {
        return CompletableFuture.supplyAsync(() -> sync.getModuleTypes(tags), Background.EXECUTOR);
    }

    /** See {@link ModuleTypes#getModuleTypes}. */
    public CompletableFuture<Object> getModuleTypes(Object tags, String typeFilter) {
        return CompletableFuture.supplyAsync(() -> sync.getModuleTypes(tags, typeFilter), Background.EXECUTOR);
    }

    /** See {@link ModuleTypes#getModuleType}. */
    public CompletableFuture<Object> getModuleType(String moduleTypeUID, String language) {
        return CompletableFuture.supplyAsync(() -> sync.getModuleType(moduleTypeUID, language), Background.EXECUTOR);
    }

    /** See {@link ModuleTypes#getModuleType}. */
    public CompletableFuture<Object> getModuleType(String moduleTypeUID) {
        return CompletableFuture.supplyAsync(() -> sync.getModuleType(moduleTypeUID), Background.EXECUTOR);
    }
}
