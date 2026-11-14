package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Asynchronous variant of {@link Items}: every method runs in the background and
 * returns a {@link CompletableFuture} (the counterpart of the Async classes in the Python library).
 */
public class AsyncItems {

    private final Items sync;
    private final OpenHABClient client;

    public AsyncItems(OpenHABClient client) {
        this.client = client;
        this.sync = new Items(client);
    }

    /** See {@link Items#getItems}. */
    public CompletableFuture<Object> getItems(String type, String tags, String metadata, Boolean recursive, String fields, Boolean staticDataOnly, String language, Boolean parents) {
        return CompletableFuture.supplyAsync(() -> sync.getItems(type, tags, metadata, recursive, fields, staticDataOnly, language, parents), Background.EXECUTOR);
    }

    /** See {@link Items#getItems}. */
    public CompletableFuture<Object> getItems() {
        return CompletableFuture.supplyAsync(() -> sync.getItems(), Background.EXECUTOR);
    }

    /** See {@link Items#getItems}. */
    public CompletableFuture<Object> getItems(String type) {
        return CompletableFuture.supplyAsync(() -> sync.getItems(type), Background.EXECUTOR);
    }

    /** See {@link Items#getItems}. */
    public CompletableFuture<Object> getItems(String type, String tags) {
        return CompletableFuture.supplyAsync(() -> sync.getItems(type, tags), Background.EXECUTOR);
    }

    /** See {@link Items#getItems}. */
    public CompletableFuture<Object> getItems(String type, String tags, String metadata) {
        return CompletableFuture.supplyAsync(() -> sync.getItems(type, tags, metadata), Background.EXECUTOR);
    }

    /** See {@link Items#getItems}. */
    public CompletableFuture<Object> getItems(String type, String tags, String metadata, Boolean recursive) {
        return CompletableFuture.supplyAsync(() -> sync.getItems(type, tags, metadata, recursive), Background.EXECUTOR);
    }

    /** See {@link Items#getItems}. */
    public CompletableFuture<Object> getItems(String type, String tags, String metadata, Boolean recursive, String fields) {
        return CompletableFuture.supplyAsync(() -> sync.getItems(type, tags, metadata, recursive, fields), Background.EXECUTOR);
    }

    /** See {@link Items#getItems}. */
    public CompletableFuture<Object> getItems(String type, String tags, String metadata, Boolean recursive, String fields, Boolean staticDataOnly) {
        return CompletableFuture.supplyAsync(() -> sync.getItems(type, tags, metadata, recursive, fields, staticDataOnly), Background.EXECUTOR);
    }

    /** See {@link Items#getItems}. */
    public CompletableFuture<Object> getItems(String type, String tags, String metadata, Boolean recursive, String fields, Boolean staticDataOnly, String language) {
        return CompletableFuture.supplyAsync(() -> sync.getItems(type, tags, metadata, recursive, fields, staticDataOnly, language), Background.EXECUTOR);
    }

    /** See {@link Items#getItems}. */
    public CompletableFuture<Object> getItems(Map<String, ?> options) {
        return CompletableFuture.supplyAsync(() -> sync.getItems(options), Background.EXECUTOR);
    }

    /** See {@link Items#addOrUpdateItems}. */
    public CompletableFuture<Object> addOrUpdateItems(List<?> items) {
        return CompletableFuture.supplyAsync(() -> sync.addOrUpdateItems(items), Background.EXECUTOR);
    }

    /** See {@link Items#getItem}. */
    public CompletableFuture<Object> getItem(String itemName, String metadata, Boolean recursive, String language, Boolean parents) {
        return CompletableFuture.supplyAsync(() -> sync.getItem(itemName, metadata, recursive, language, parents), Background.EXECUTOR);
    }

    /** See {@link Items#getItem}. */
    public CompletableFuture<Object> getItem(String itemName) {
        return CompletableFuture.supplyAsync(() -> sync.getItem(itemName), Background.EXECUTOR);
    }

    /** See {@link Items#getItem}. */
    public CompletableFuture<Object> getItem(String itemName, String metadata) {
        return CompletableFuture.supplyAsync(() -> sync.getItem(itemName, metadata), Background.EXECUTOR);
    }

    /** See {@link Items#getItem}. */
    public CompletableFuture<Object> getItem(String itemName, String metadata, Boolean recursive) {
        return CompletableFuture.supplyAsync(() -> sync.getItem(itemName, metadata, recursive), Background.EXECUTOR);
    }

    /** See {@link Items#getItem}. */
    public CompletableFuture<Object> getItem(String itemName, String metadata, Boolean recursive, String language) {
        return CompletableFuture.supplyAsync(() -> sync.getItem(itemName, metadata, recursive, language), Background.EXECUTOR);
    }

    /** See {@link Items#getItem}. */
    public CompletableFuture<Object> getItem(String itemName, Map<String, ?> options) {
        return CompletableFuture.supplyAsync(() -> sync.getItem(itemName, options), Background.EXECUTOR);
    }

    /** See {@link Items#addOrUpdateItem}. */
    public CompletableFuture<Object> addOrUpdateItem(String itemName, Map<String, Object> itemData, String language) {
        return CompletableFuture.supplyAsync(() -> sync.addOrUpdateItem(itemName, itemData, language), Background.EXECUTOR);
    }

    /** See {@link Items#addOrUpdateItem}. */
    public CompletableFuture<Object> addOrUpdateItem(String itemName, Map<String, Object> itemData) {
        return CompletableFuture.supplyAsync(() -> sync.addOrUpdateItem(itemName, itemData), Background.EXECUTOR);
    }

    /** See {@link Items#sendCommand}. */
    public CompletableFuture<Object> sendCommand(String itemName, String command, String source) {
        return CompletableFuture.supplyAsync(() -> sync.sendCommand(itemName, command, source), Background.EXECUTOR);
    }

    /** See {@link Items#sendCommand}. */
    public CompletableFuture<Object> sendCommand(String itemName, String command) {
        return CompletableFuture.supplyAsync(() -> sync.sendCommand(itemName, command), Background.EXECUTOR);
    }

    /** See {@link Items#postUpdate}. */
    public CompletableFuture<Object> postUpdate(String itemName, String state, String source) {
        return CompletableFuture.supplyAsync(() -> sync.postUpdate(itemName, state, source), Background.EXECUTOR);
    }

    /** See {@link Items#postUpdate}. */
    public CompletableFuture<Object> postUpdate(String itemName, String state) {
        return CompletableFuture.supplyAsync(() -> sync.postUpdate(itemName, state), Background.EXECUTOR);
    }

    /** See {@link Items#deleteItem}. */
    public CompletableFuture<Object> deleteItem(String itemName) {
        return CompletableFuture.supplyAsync(() -> sync.deleteItem(itemName), Background.EXECUTOR);
    }

    /** See {@link Items#addGroupMember}. */
    public CompletableFuture<Object> addGroupMember(String itemName, String memberItemName) {
        return CompletableFuture.supplyAsync(() -> sync.addGroupMember(itemName, memberItemName), Background.EXECUTOR);
    }

    /** See {@link Items#removeGroupMember}. */
    public CompletableFuture<Object> removeGroupMember(String itemName, String memberItemName) {
        return CompletableFuture.supplyAsync(() -> sync.removeGroupMember(itemName, memberItemName), Background.EXECUTOR);
    }

    /** See {@link Items#addMetadata}. */
    public CompletableFuture<Object> addMetadata(String itemName, String namespace, Map<String, Object> metadata) {
        return CompletableFuture.supplyAsync(() -> sync.addMetadata(itemName, namespace, metadata), Background.EXECUTOR);
    }

    /** See {@link Items#removeMetadata}. */
    public CompletableFuture<Object> removeMetadata(String itemName, String namespace) {
        return CompletableFuture.supplyAsync(() -> sync.removeMetadata(itemName, namespace), Background.EXECUTOR);
    }

    /** See {@link Items#getMetadataNamespaces}. */
    public CompletableFuture<Object> getMetadataNamespaces(String itemName, String language) {
        return CompletableFuture.supplyAsync(() -> sync.getMetadataNamespaces(itemName, language), Background.EXECUTOR);
    }

    /** See {@link Items#getMetadataNamespaces}. */
    public CompletableFuture<Object> getMetadataNamespaces(String itemName) {
        return CompletableFuture.supplyAsync(() -> sync.getMetadataNamespaces(itemName), Background.EXECUTOR);
    }

    /** See {@link Items#getSemanticItem}. */
    public CompletableFuture<Object> getSemanticItem(String itemName, String semanticClass, String language) {
        return CompletableFuture.supplyAsync(() -> sync.getSemanticItem(itemName, semanticClass, language), Background.EXECUTOR);
    }

    /** See {@link Items#getSemanticItem}. */
    public CompletableFuture<Object> getSemanticItem(String itemName, String semanticClass) {
        return CompletableFuture.supplyAsync(() -> sync.getSemanticItem(itemName, semanticClass), Background.EXECUTOR);
    }

    /** See {@link Items#getItemState}. */
    public CompletableFuture<Object> getItemState(String itemName) {
        return CompletableFuture.supplyAsync(() -> sync.getItemState(itemName), Background.EXECUTOR);
    }

    /** See {@link Items#updateItemState}. */
    public CompletableFuture<Object> updateItemState(String itemName, String state, String language, String source) {
        return CompletableFuture.supplyAsync(() -> sync.updateItemState(itemName, state, language, source), Background.EXECUTOR);
    }

    /** See {@link Items#updateItemState}. */
    public CompletableFuture<Object> updateItemState(String itemName, String state) {
        return CompletableFuture.supplyAsync(() -> sync.updateItemState(itemName, state), Background.EXECUTOR);
    }

    /** See {@link Items#updateItemState}. */
    public CompletableFuture<Object> updateItemState(String itemName, String state, String language) {
        return CompletableFuture.supplyAsync(() -> sync.updateItemState(itemName, state, language), Background.EXECUTOR);
    }

    /** See {@link Items#updateItemState}. */
    public CompletableFuture<Object> updateItemState(String itemName, String state, Map<String, ?> options) {
        return CompletableFuture.supplyAsync(() -> sync.updateItemState(itemName, state, options), Background.EXECUTOR);
    }

    /** See {@link Items#addTag}. */
    public CompletableFuture<Object> addTag(String itemName, String tag) {
        return CompletableFuture.supplyAsync(() -> sync.addTag(itemName, tag), Background.EXECUTOR);
    }

    /** See {@link Items#removeTag}. */
    public CompletableFuture<Object> removeTag(String itemName, String tag) {
        return CompletableFuture.supplyAsync(() -> sync.removeTag(itemName, tag), Background.EXECUTOR);
    }

    /** See {@link Items#purgeOrphanedMetadata}. */
    public CompletableFuture<Object> purgeOrphanedMetadata() {
        return CompletableFuture.supplyAsync(() -> sync.purgeOrphanedMetadata(), Background.EXECUTOR);
    }
}
