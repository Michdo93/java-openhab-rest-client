package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Asynchronous variant of {@link ChannelEvents}: every method runs in the background and
 * returns a {@link CompletableFuture} (the counterpart of the Async classes in the Python library).
 */
public class AsyncChannelEvents {

    private final ChannelEvents sync;
    private final OpenHABClient client;

    public AsyncChannelEvents(OpenHABClient client) {
        this.client = client;
        this.sync = new ChannelEvents(client);
    }

    /** See {@link ChannelEvents#ChannelDescriptionChangedEvent}. */
    public CompletableFuture<SSEConnection> ChannelDescriptionChangedEvent(String channelUID) {
        return CompletableFuture.supplyAsync(() -> sync.ChannelDescriptionChangedEvent(channelUID), Background.EXECUTOR);
    }

    /** See {@link ChannelEvents#ChannelDescriptionChangedEvent}. */
    public CompletableFuture<SSEConnection> ChannelDescriptionChangedEvent() {
        return CompletableFuture.supplyAsync(() -> sync.ChannelDescriptionChangedEvent(), Background.EXECUTOR);
    }

    /** See {@link ChannelEvents#ChannelTriggeredEvent}. */
    public CompletableFuture<SSEConnection> ChannelTriggeredEvent(String channelUID) {
        return CompletableFuture.supplyAsync(() -> sync.ChannelTriggeredEvent(channelUID), Background.EXECUTOR);
    }

    /** See {@link ChannelEvents#ChannelTriggeredEvent}. */
    public CompletableFuture<SSEConnection> ChannelTriggeredEvent() {
        return CompletableFuture.supplyAsync(() -> sync.ChannelTriggeredEvent(), Background.EXECUTOR);
    }
}
