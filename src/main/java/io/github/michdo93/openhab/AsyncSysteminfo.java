package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Asynchronous variant of {@link Systeminfo}: every method runs in the background and
 * returns a {@link CompletableFuture} (the counterpart of the Async classes in the Python library).
 */
public class AsyncSysteminfo {

    private final Systeminfo sync;
    private final OpenHABClient client;

    public AsyncSysteminfo(OpenHABClient client) {
        this.client = client;
        this.sync = new Systeminfo(client);
    }

    /** See {@link Systeminfo#getSystemInfo}. */
    public CompletableFuture<Object> getSystemInfo() {
        return CompletableFuture.supplyAsync(() -> sync.getSystemInfo(), Background.EXECUTOR);
    }

    /** See {@link Systeminfo#getUoMInfo}. */
    public CompletableFuture<Object> getUoMInfo() {
        return CompletableFuture.supplyAsync(() -> sync.getUoMInfo(), Background.EXECUTOR);
    }
}
