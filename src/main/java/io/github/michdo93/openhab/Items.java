package io.github.michdo93.openhab;

import java.util.Map;

import static io.github.michdo93.openhab.OpenHABClient.headers;
import static io.github.michdo93.openhab.OpenHABClient.params;

/**
 * openHAB Items REST API.
 *
 * <pre>{@code
 * OpenHABClient client = new OpenHABClient("http://127.0.0.1:8080", "openhab", "habopen");
 * Items items = new Items(client);
 * Object allItems = items.getItems();
 * items.sendCommand("LivingRoomLight", "ON");
 * }</pre>
 */
public class Items {

    private final OpenHABClient client;

    public Items(OpenHABClient client) {
        this.client = client;
    }

    // ── getItems ──────────────────────────────────────────────────────────────

    public Object getItems() throws OpenHABException {
        return getItems(null, null, ".*", false, null, false, null);
    }

    public Object getItems(String type, String tags, String metadata,
                           boolean recursive, String fields,
                           boolean staticDataOnly, String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/items", h, params(
                "type",           type,
                "tags",           tags,
                "metadata",       metadata,
                "recursive",      String.valueOf(recursive),
                "fields",         fields,
                "staticDataOnly", String.valueOf(staticDataOnly)));
    }

    // ── addOrUpdateItems ──────────────────────────────────────────────────────

    public Object addOrUpdateItems(String itemsJson) throws OpenHABException {
        return client.put("/items",
                headers("Content-Type", "application/json", "Accept", "*/*"),
                itemsJson, null);
    }

    // ── getItem ───────────────────────────────────────────────────────────────

    public Object getItem(String itemName) throws OpenHABException {
        return getItem(itemName, ".*", true, null);
    }

    public Object getItem(String itemName, String metadata,
                          boolean recursive, String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/items/" + itemName, h,
                params("metadata", metadata, "recursive", String.valueOf(recursive)));
    }

    // ── addOrUpdateItem ───────────────────────────────────────────────────────

    public Object addOrUpdateItem(String itemName, String itemDataJson) throws OpenHABException {
        return addOrUpdateItem(itemName, itemDataJson, null);
    }

    public Object addOrUpdateItem(String itemName, String itemDataJson,
                                  String language) throws OpenHABException {
        Map<String, String> h = headers("Content-Type", "application/json", "Accept", "*/*");
        if (language != null) h.put("Accept-Language", language);
        return client.put("/items/" + itemName, h, itemDataJson, null);
    }

    // ── sendCommand ───────────────────────────────────────────────────────────

    public Object sendCommand(String itemName, String command) throws OpenHABException {
        return client.post("/items/" + itemName,
                headers("Content-Type", "text/plain"),
                command, null);
    }

    // ── postUpdate (alias for updateItemState) ────────────────────────────────

    public Object postUpdate(String itemName, String state) throws OpenHABException {
        return updateItemState(itemName, state);
    }

    // ── deleteItem ────────────────────────────────────────────────────────────

    public Object deleteItem(String itemName) throws OpenHABException {
        return client.delete("/items/" + itemName);
    }

    // ── group members ─────────────────────────────────────────────────────────

    public Object addGroupMember(String itemName, String memberItemName) throws OpenHABException {
        return client.put("/items/" + itemName + "/members/" + memberItemName, null, null, null);
    }

    public Object removeGroupMember(String itemName, String memberItemName) throws OpenHABException {
        return client.delete("/items/" + itemName + "/members/" + memberItemName);
    }

    // ── metadata ─────────────────────────────────────────────────────────────

    public Object addMetadata(String itemName, String namespace,
                              String metadataJson) throws OpenHABException {
        return client.put("/items/" + itemName + "/metadata/" + namespace,
                headers("Content-Type", "application/json"), metadataJson, null);
    }

    public Object removeMetadata(String itemName, String namespace) throws OpenHABException {
        return client.delete("/items/" + itemName + "/metadata/" + namespace);
    }

    public Object getMetadataNamespaces(String itemName) throws OpenHABException {
        return getMetadataNamespaces(itemName, null);
    }

    public Object getMetadataNamespaces(String itemName, String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/items/" + itemName + "/metadata/namespaces", h, null);
    }

    // ── semantic ─────────────────────────────────────────────────────────────

    public Object getSemanticItem(String itemName, String semanticClass) throws OpenHABException {
        return getSemanticItem(itemName, semanticClass, null);
    }

    public Object getSemanticItem(String itemName, String semanticClass,
                                  String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/items/" + itemName + "/semantic/" + semanticClass, h, null);
    }

    // ── state ─────────────────────────────────────────────────────────────────

    public Object getItemState(String itemName) throws OpenHABException {
        return client.get("/items/" + itemName + "/state",
                headers("Accept", "text/plain"), null);
    }

    public Object updateItemState(String itemName, String state) throws OpenHABException {
        return updateItemState(itemName, state, null);
    }

    public Object updateItemState(String itemName, String state,
                                  String language) throws OpenHABException {
        Map<String, String> h = headers("Content-Type", "text/plain");
        if (language != null) h.put("Accept-Language", language);
        return client.put("/items/" + itemName + "/state", h, state, null);
    }

    // ── tags ─────────────────────────────────────────────────────────────────

    public Object addTag(String itemName, String tag) throws OpenHABException {
        return client.put("/items/" + itemName + "/tags/" + tag, null, null, null);
    }

    public Object removeTag(String itemName, String tag) throws OpenHABException {
        return client.delete("/items/" + itemName + "/tags/" + tag);
    }

    // ── misc ──────────────────────────────────────────────────────────────────

    public Object purgeOrphanedMetadata() throws OpenHABException {
        return client.post("/items/metadata/purge", null, null, null);
    }
}
