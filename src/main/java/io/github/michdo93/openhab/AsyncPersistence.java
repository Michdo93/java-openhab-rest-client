package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Asynchronous variant of {@link Persistence}: every method runs in the background and
 * returns a {@link CompletableFuture} (the counterpart of the Async classes in the Python library).
 */
public class AsyncPersistence {

    private final Persistence sync;
    private final OpenHABClient client;

    public AsyncPersistence(OpenHABClient client) {
        this.client = client;
        this.sync = new Persistence(client);
    }

    /** See {@link Persistence#getServices}. */
    public CompletableFuture<Object> getServices(String language) {
        return CompletableFuture.supplyAsync(() -> sync.getServices(language), Background.EXECUTOR);
    }

    /** See {@link Persistence#getServices}. */
    public CompletableFuture<Object> getServices() {
        return CompletableFuture.supplyAsync(() -> sync.getServices(), Background.EXECUTOR);
    }

    /** See {@link Persistence#getServiceConfiguration}. */
    public CompletableFuture<Object> getServiceConfiguration(String serviceID) {
        return CompletableFuture.supplyAsync(() -> sync.getServiceConfiguration(serviceID), Background.EXECUTOR);
    }

    /** See {@link Persistence#setServiceConfiguration}. */
    public CompletableFuture<Object> setServiceConfiguration(String serviceID, Map<String, Object> config) {
        return CompletableFuture.supplyAsync(() -> sync.setServiceConfiguration(serviceID, config), Background.EXECUTOR);
    }

    /** See {@link Persistence#deleteServiceConfiguration}. */
    public CompletableFuture<Object> deleteServiceConfiguration(String serviceID) {
        return CompletableFuture.supplyAsync(() -> sync.deleteServiceConfiguration(serviceID), Background.EXECUTOR);
    }

    /** See {@link Persistence#getItemsFromService}. */
    public CompletableFuture<Object> getItemsFromService(String serviceID, String itemName) {
        return CompletableFuture.supplyAsync(() -> sync.getItemsFromService(serviceID, itemName), Background.EXECUTOR);
    }

    /** See {@link Persistence#getItemsFromService}. */
    public CompletableFuture<Object> getItemsFromService() {
        return CompletableFuture.supplyAsync(() -> sync.getItemsFromService(), Background.EXECUTOR);
    }

    /** See {@link Persistence#getItemsFromService}. */
    public CompletableFuture<Object> getItemsFromService(String serviceID) {
        return CompletableFuture.supplyAsync(() -> sync.getItemsFromService(serviceID), Background.EXECUTOR);
    }

    /** See {@link Persistence#getItemsFromService}. */
    public CompletableFuture<Object> getItemsFromService(Map<String, ?> options) {
        return CompletableFuture.supplyAsync(() -> sync.getItemsFromService(options), Background.EXECUTOR);
    }

    /** See {@link Persistence#getItemPersistenceData}. */
    public CompletableFuture<Object> getItemPersistenceData(String itemName, String serviceID, String startTime, String endTime, Integer page, Integer pageLength, Boolean boundary, Boolean itemState, Boolean displayState, String language) {
        return CompletableFuture.supplyAsync(() -> sync.getItemPersistenceData(itemName, serviceID, startTime, endTime, page, pageLength, boundary, itemState, displayState, language), Background.EXECUTOR);
    }

    /** See {@link Persistence#getItemPersistenceData}. */
    public CompletableFuture<Object> getItemPersistenceData(String itemName) {
        return CompletableFuture.supplyAsync(() -> sync.getItemPersistenceData(itemName), Background.EXECUTOR);
    }

    /** See {@link Persistence#getItemPersistenceData}. */
    public CompletableFuture<Object> getItemPersistenceData(String itemName, String serviceID) {
        return CompletableFuture.supplyAsync(() -> sync.getItemPersistenceData(itemName, serviceID), Background.EXECUTOR);
    }

    /** See {@link Persistence#getItemPersistenceData}. */
    public CompletableFuture<Object> getItemPersistenceData(String itemName, String serviceID, String startTime) {
        return CompletableFuture.supplyAsync(() -> sync.getItemPersistenceData(itemName, serviceID, startTime), Background.EXECUTOR);
    }

    /** See {@link Persistence#getItemPersistenceData}. */
    public CompletableFuture<Object> getItemPersistenceData(String itemName, String serviceID, String startTime, String endTime) {
        return CompletableFuture.supplyAsync(() -> sync.getItemPersistenceData(itemName, serviceID, startTime, endTime), Background.EXECUTOR);
    }

    /** See {@link Persistence#getItemPersistenceData}. */
    public CompletableFuture<Object> getItemPersistenceData(String itemName, String serviceID, String startTime, String endTime, Integer page) {
        return CompletableFuture.supplyAsync(() -> sync.getItemPersistenceData(itemName, serviceID, startTime, endTime, page), Background.EXECUTOR);
    }

    /** See {@link Persistence#getItemPersistenceData}. */
    public CompletableFuture<Object> getItemPersistenceData(String itemName, String serviceID, String startTime, String endTime, Integer page, Integer pageLength) {
        return CompletableFuture.supplyAsync(() -> sync.getItemPersistenceData(itemName, serviceID, startTime, endTime, page, pageLength), Background.EXECUTOR);
    }

    /** See {@link Persistence#getItemPersistenceData}. */
    public CompletableFuture<Object> getItemPersistenceData(String itemName, String serviceID, String startTime, String endTime, Integer page, Integer pageLength, Boolean boundary) {
        return CompletableFuture.supplyAsync(() -> sync.getItemPersistenceData(itemName, serviceID, startTime, endTime, page, pageLength, boundary), Background.EXECUTOR);
    }

    /** See {@link Persistence#getItemPersistenceData}. */
    public CompletableFuture<Object> getItemPersistenceData(String itemName, String serviceID, String startTime, String endTime, Integer page, Integer pageLength, Boolean boundary, Boolean itemState) {
        return CompletableFuture.supplyAsync(() -> sync.getItemPersistenceData(itemName, serviceID, startTime, endTime, page, pageLength, boundary, itemState), Background.EXECUTOR);
    }

    /** See {@link Persistence#getItemPersistenceData}. */
    public CompletableFuture<Object> getItemPersistenceData(String itemName, String serviceID, String startTime, String endTime, Integer page, Integer pageLength, Boolean boundary, Boolean itemState, Boolean displayState) {
        return CompletableFuture.supplyAsync(() -> sync.getItemPersistenceData(itemName, serviceID, startTime, endTime, page, pageLength, boundary, itemState, displayState), Background.EXECUTOR);
    }

    /** See {@link Persistence#getItemPersistenceData}. */
    public CompletableFuture<Object> getItemPersistenceData(String itemName, Map<String, ?> options) {
        return CompletableFuture.supplyAsync(() -> sync.getItemPersistenceData(itemName, options), Background.EXECUTOR);
    }

    /** See {@link Persistence#getItemPersistenceData}. */
    public CompletableFuture<Object> getItemPersistenceData(String itemName, String serviceID, Map<String, ?> options) {
        return CompletableFuture.supplyAsync(() -> sync.getItemPersistenceData(itemName, serviceID, options), Background.EXECUTOR);
    }

    /** See {@link Persistence#storeItemData}. */
    public CompletableFuture<Object> storeItemData(String itemName, String time, String state, String serviceID) {
        return CompletableFuture.supplyAsync(() -> sync.storeItemData(itemName, time, state, serviceID), Background.EXECUTOR);
    }

    /** See {@link Persistence#storeItemData}. */
    public CompletableFuture<Object> storeItemData(String itemName, String time, String state) {
        return CompletableFuture.supplyAsync(() -> sync.storeItemData(itemName, time, state), Background.EXECUTOR);
    }

    /** See {@link Persistence#deleteItemData}. */
    public CompletableFuture<Object> deleteItemData(String itemName, String startTime, String endTime, String serviceID) {
        return CompletableFuture.supplyAsync(() -> sync.deleteItemData(itemName, startTime, endTime, serviceID), Background.EXECUTOR);
    }
}
