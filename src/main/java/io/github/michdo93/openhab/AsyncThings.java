package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Asynchronous variant of {@link Things}: every method runs in the background and
 * returns a {@link CompletableFuture} (the counterpart of the Async classes in the Python library).
 */
public class AsyncThings {

    private final Things sync;
    private final OpenHABClient client;

    public AsyncThings(OpenHABClient client) {
        this.client = client;
        this.sync = new Things(client);
    }

    /** See {@link Things#getThings}. */
    public CompletableFuture<Object> getThings(Boolean summary, Boolean staticDataOnly, String language) {
        return CompletableFuture.supplyAsync(() -> sync.getThings(summary, staticDataOnly, language), Background.EXECUTOR);
    }

    /** See {@link Things#getThings}. */
    public CompletableFuture<Object> getThings() {
        return CompletableFuture.supplyAsync(() -> sync.getThings(), Background.EXECUTOR);
    }

    /** See {@link Things#getThings}. */
    public CompletableFuture<Object> getThings(Boolean summary) {
        return CompletableFuture.supplyAsync(() -> sync.getThings(summary), Background.EXECUTOR);
    }

    /** See {@link Things#getThings}. */
    public CompletableFuture<Object> getThings(Boolean summary, Boolean staticDataOnly) {
        return CompletableFuture.supplyAsync(() -> sync.getThings(summary, staticDataOnly), Background.EXECUTOR);
    }

    /** See {@link Things#getThings}. */
    public CompletableFuture<Object> getThings(Map<String, ?> options) {
        return CompletableFuture.supplyAsync(() -> sync.getThings(options), Background.EXECUTOR);
    }

    /** See {@link Things#createThing}. */
    public CompletableFuture<Object> createThing(Map<String, Object> thingData, String language) {
        return CompletableFuture.supplyAsync(() -> sync.createThing(thingData, language), Background.EXECUTOR);
    }

    /** See {@link Things#createThing}. */
    public CompletableFuture<Object> createThing(Map<String, Object> thingData) {
        return CompletableFuture.supplyAsync(() -> sync.createThing(thingData), Background.EXECUTOR);
    }

    /** See {@link Things#getThing}. */
    public CompletableFuture<Object> getThing(String thingUID, String language) {
        return CompletableFuture.supplyAsync(() -> sync.getThing(thingUID, language), Background.EXECUTOR);
    }

    /** See {@link Things#getThing}. */
    public CompletableFuture<Object> getThing(String thingUID) {
        return CompletableFuture.supplyAsync(() -> sync.getThing(thingUID), Background.EXECUTOR);
    }

    /** See {@link Things#updateThing}. */
    public CompletableFuture<Object> updateThing(String thingUID, Map<String, Object> thingData, String language) {
        return CompletableFuture.supplyAsync(() -> sync.updateThing(thingUID, thingData, language), Background.EXECUTOR);
    }

    /** See {@link Things#updateThing}. */
    public CompletableFuture<Object> updateThing(String thingUID, Map<String, Object> thingData) {
        return CompletableFuture.supplyAsync(() -> sync.updateThing(thingUID, thingData), Background.EXECUTOR);
    }

    /** See {@link Things#deleteThing}. */
    public CompletableFuture<Object> deleteThing(String thingUID, Boolean force, String language) {
        return CompletableFuture.supplyAsync(() -> sync.deleteThing(thingUID, force, language), Background.EXECUTOR);
    }

    /** See {@link Things#deleteThing}. */
    public CompletableFuture<Object> deleteThing(String thingUID) {
        return CompletableFuture.supplyAsync(() -> sync.deleteThing(thingUID), Background.EXECUTOR);
    }

    /** See {@link Things#deleteThing}. */
    public CompletableFuture<Object> deleteThing(String thingUID, Boolean force) {
        return CompletableFuture.supplyAsync(() -> sync.deleteThing(thingUID, force), Background.EXECUTOR);
    }

    /** See {@link Things#deleteThing}. */
    public CompletableFuture<Object> deleteThing(String thingUID, Map<String, ?> options) {
        return CompletableFuture.supplyAsync(() -> sync.deleteThing(thingUID, options), Background.EXECUTOR);
    }

    /** See {@link Things#updateThingConfiguration}. */
    public CompletableFuture<Object> updateThingConfiguration(String thingUID, Map<String, Object> configurationData, String language) {
        return CompletableFuture.supplyAsync(() -> sync.updateThingConfiguration(thingUID, configurationData, language), Background.EXECUTOR);
    }

    /** See {@link Things#updateThingConfiguration}. */
    public CompletableFuture<Object> updateThingConfiguration(String thingUID, Map<String, Object> configurationData) {
        return CompletableFuture.supplyAsync(() -> sync.updateThingConfiguration(thingUID, configurationData), Background.EXECUTOR);
    }

    /** See {@link Things#getThingConfigStatus}. */
    public CompletableFuture<Object> getThingConfigStatus(String thingUID, String language) {
        return CompletableFuture.supplyAsync(() -> sync.getThingConfigStatus(thingUID, language), Background.EXECUTOR);
    }

    /** See {@link Things#getThingConfigStatus}. */
    public CompletableFuture<Object> getThingConfigStatus(String thingUID) {
        return CompletableFuture.supplyAsync(() -> sync.getThingConfigStatus(thingUID), Background.EXECUTOR);
    }

    /** See {@link Things#setThingStatus}. */
    public CompletableFuture<Object> setThingStatus(String thingUID, Boolean enabled, String language) {
        return CompletableFuture.supplyAsync(() -> sync.setThingStatus(thingUID, enabled, language), Background.EXECUTOR);
    }

    /** See {@link Things#setThingStatus}. */
    public CompletableFuture<Object> setThingStatus(String thingUID, Boolean enabled) {
        return CompletableFuture.supplyAsync(() -> sync.setThingStatus(thingUID, enabled), Background.EXECUTOR);
    }

    /** See {@link Things#enableThing}. */
    public CompletableFuture<Object> enableThing(String thingUID) {
        return CompletableFuture.supplyAsync(() -> sync.enableThing(thingUID), Background.EXECUTOR);
    }

    /** See {@link Things#disableThing}. */
    public CompletableFuture<Object> disableThing(String thingUID) {
        return CompletableFuture.supplyAsync(() -> sync.disableThing(thingUID), Background.EXECUTOR);
    }

    /** See {@link Things#updateThingFirmware}. */
    public CompletableFuture<Object> updateThingFirmware(String thingUID, String firmwareVersion, String language) {
        return CompletableFuture.supplyAsync(() -> sync.updateThingFirmware(thingUID, firmwareVersion, language), Background.EXECUTOR);
    }

    /** See {@link Things#updateThingFirmware}. */
    public CompletableFuture<Object> updateThingFirmware(String thingUID, String firmwareVersion) {
        return CompletableFuture.supplyAsync(() -> sync.updateThingFirmware(thingUID, firmwareVersion), Background.EXECUTOR);
    }

    /** See {@link Things#getThingFirmwareStatus}. */
    public CompletableFuture<Object> getThingFirmwareStatus(String thingUID, String language) {
        return CompletableFuture.supplyAsync(() -> sync.getThingFirmwareStatus(thingUID, language), Background.EXECUTOR);
    }

    /** See {@link Things#getThingFirmwareStatus}. */
    public CompletableFuture<Object> getThingFirmwareStatus(String thingUID) {
        return CompletableFuture.supplyAsync(() -> sync.getThingFirmwareStatus(thingUID), Background.EXECUTOR);
    }

    /** See {@link Things#getThingFirmwares}. */
    public CompletableFuture<Object> getThingFirmwares(String thingUID, String language) {
        return CompletableFuture.supplyAsync(() -> sync.getThingFirmwares(thingUID, language), Background.EXECUTOR);
    }

    /** See {@link Things#getThingFirmwares}. */
    public CompletableFuture<Object> getThingFirmwares(String thingUID) {
        return CompletableFuture.supplyAsync(() -> sync.getThingFirmwares(thingUID), Background.EXECUTOR);
    }

    /** See {@link Things#getThingStatus}. */
    public CompletableFuture<Object> getThingStatus(String thingUID, String language) {
        return CompletableFuture.supplyAsync(() -> sync.getThingStatus(thingUID, language), Background.EXECUTOR);
    }

    /** See {@link Things#getThingStatus}. */
    public CompletableFuture<Object> getThingStatus(String thingUID) {
        return CompletableFuture.supplyAsync(() -> sync.getThingStatus(thingUID), Background.EXECUTOR);
    }
}
