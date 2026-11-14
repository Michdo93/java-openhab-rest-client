package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Asynchronous variant of {@link Logging}: every method runs in the background and
 * returns a {@link CompletableFuture} (the counterpart of the Async classes in the Python library).
 */
public class AsyncLogging {

    private final Logging sync;
    private final OpenHABClient client;

    public AsyncLogging(OpenHABClient client) {
        this.client = client;
        this.sync = new Logging(client);
    }

    /** See {@link Logging#getLoggers}. */
    public CompletableFuture<Object> getLoggers() {
        return CompletableFuture.supplyAsync(() -> sync.getLoggers(), Background.EXECUTOR);
    }

    /** See {@link Logging#getLogger}. */
    public CompletableFuture<Object> getLogger(String loggerName) {
        return CompletableFuture.supplyAsync(() -> sync.getLogger(loggerName), Background.EXECUTOR);
    }

    /** See {@link Logging#modifyOrAddLogger}. */
    public CompletableFuture<Object> modifyOrAddLogger(String loggerName, String level) {
        return CompletableFuture.supplyAsync(() -> sync.modifyOrAddLogger(loggerName, level), Background.EXECUTOR);
    }

    /** See {@link Logging#removeLogger}. */
    public CompletableFuture<Object> removeLogger(String loggerName) {
        return CompletableFuture.supplyAsync(() -> sync.removeLogger(loggerName), Background.EXECUTOR);
    }
}
