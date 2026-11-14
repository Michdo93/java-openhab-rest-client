package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;

/**
 * <p>Generated from Items.py of python-openhab-rest-client (tools/py2java.py).
 */
@SuppressWarnings({"unused", "unchecked"})
public class Items {

    private final OpenHABClient client;

    /**
     * Initializes the Items class with an OpenHABClient object.
     *
     * @param client an instance of OpenHABClient that is used for REST-API communication
     */
    public Items(OpenHABClient client) {
        this.client = client;
    }

    /**
     * Get all available items.
     *
     * @param type: Optional; Item type filter.
     * @param tags: Optional; Item tag filter.
     * @param metadata: Optional; Metadata selector (default: .*).
     * @param recursive: Optional; Whether to fetch group members recursively (default: False).
     * @param fields: Optional; Limit to specific fields (comma-separated).
     * @param staticDataOnly: Optional; Only returns cached data (default: False).
     * @param language: Optional; Language filter for headers "Accept-Language".
     * @param parents: Optional; Include the parent groups of each item (openHAB 4.1+).
     *
     * @return A list containing the item data as returned by the API.
     */
    public Object getItems(String type, String tags, String metadata, Boolean recursive, String fields, Boolean staticDataOnly, String language, Boolean parents) {
        if (metadata == null) {
            metadata = ".*";
        }
        if (recursive == null) {
            recursive = false;
        }
        if (staticDataOnly == null) {
            staticDataOnly = false;
        }
        Object headers = null, params = null, response = null, status_code = null;
        headers = Py.dict("Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        params = Py.dict("type", type, "tags", tags, "metadata", metadata, "recursive", Py.lower(Py.str(recursive)), "fields", fields, "staticDataOnly", Py.lower(Py.str(staticDataOnly)), "parents", parents);
        params = Py.withoutNone(params);
        try {
            response = this.client.get("/items", Py.m(headers), Py.m(params));
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (!Py.eq(status_code, 200)) {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #getItems(String, String, String, Boolean, String, Boolean, String, Boolean)} with default values for the remaining parameters. */
    public Object getItems() {
        return getItems(null, null, null, null, null, null, null, null);
    }

    /** Like {@link #getItems(String, String, String, Boolean, String, Boolean, String, Boolean)} with default values for the remaining parameters. */
    public Object getItems(String type) {
        return getItems(type, null, null, null, null, null, null, null);
    }

    /** Like {@link #getItems(String, String, String, Boolean, String, Boolean, String, Boolean)} with default values for the remaining parameters. */
    public Object getItems(String type, String tags) {
        return getItems(type, tags, null, null, null, null, null, null);
    }

    /** Like {@link #getItems(String, String, String, Boolean, String, Boolean, String, Boolean)} with default values for the remaining parameters. */
    public Object getItems(String type, String tags, String metadata) {
        return getItems(type, tags, metadata, null, null, null, null, null);
    }

    /** Like {@link #getItems(String, String, String, Boolean, String, Boolean, String, Boolean)} with default values for the remaining parameters. */
    public Object getItems(String type, String tags, String metadata, Boolean recursive) {
        return getItems(type, tags, metadata, recursive, null, null, null, null);
    }

    /** Like {@link #getItems(String, String, String, Boolean, String, Boolean, String, Boolean)} with default values for the remaining parameters. */
    public Object getItems(String type, String tags, String metadata, Boolean recursive, String fields) {
        return getItems(type, tags, metadata, recursive, fields, null, null, null);
    }

    /** Like {@link #getItems(String, String, String, Boolean, String, Boolean, String, Boolean)} with default values for the remaining parameters. */
    public Object getItems(String type, String tags, String metadata, Boolean recursive, String fields, Boolean staticDataOnly) {
        return getItems(type, tags, metadata, recursive, fields, staticDataOnly, null, null);
    }

    /** Like {@link #getItems(String, String, String, Boolean, String, Boolean, String, Boolean)} with default values for the remaining parameters. */
    public Object getItems(String type, String tags, String metadata, Boolean recursive, String fields, Boolean staticDataOnly, String language) {
        return getItems(type, tags, metadata, recursive, fields, staticDataOnly, language, null);
    }

    /**
     * Like {@link #getItems(String, String, String, Boolean, String, Boolean, String, Boolean)}, the optional parameters given by name,
     * e.g. {@code Map.of("type", …)}. Allowed: type, tags, metadata, recursive, fields, staticDataOnly, language, parents.
     */
    public Object getItems(Map<String, ?> options) {
        Py.checkOptions(options, "getItems", "type", "tags", "metadata", "recursive", "fields", "staticDataOnly", "language", "parents");
        return getItems(Py.opt(options, "type", String.class), Py.opt(options, "tags", String.class), Py.opt(options, "metadata", String.class), Py.opt(options, "recursive", Boolean.class), Py.opt(options, "fields", String.class), Py.opt(options, "staticDataOnly", Boolean.class), Py.opt(options, "language", String.class), Py.opt(options, "parents", Boolean.class));
    }

    /**
     * Adds a list of items to the registry or updates the existing items.
     *
     * @param items: A list of item data (Dictionary).
     *
     * @return A response object or confirmation that the items were successfully added or updated.
     */
    public Object addOrUpdateItems(List<?> items) {
        Object response = null, status_code = null;
        try {
            response = this.client.put("/items", Py.m(Py.dict("Content-Type", "application/json", "Accept", "*/*")), Py.dumps(items), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 400)) {
                return Py.dict("error", "Payload is invalid.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 400)) {
            return Py.dict("error", "Payload is invalid.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Gets a single item.
     *
     * @param itemName: The name of the item.
     * @param metadata: Optional; Metadata selector (default: .*).
     * @param recursive: Optional; Whether to fetch group members recursively (default: True).
     * @param language: Optional; Language filter for headers "Accept-Language".
     *
     * @return A dictionary containing the requested item data.
     */
    public Object getItem(String itemName, String metadata, Boolean recursive, String language, Boolean parents) {
        if (metadata == null) {
            metadata = ".*";
        }
        if (recursive == null) {
            recursive = true;
        }
        Object headers = null, params = null, response = null, status_code = null;
        headers = Py.dict("Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        params = Py.dict("metadata", metadata, "recursive", Py.lower(Py.str(recursive)), "parents", parents);
        try {
            response = this.client.get(("/items/" + Py.str(itemName)), Py.m(headers), Py.m(params));
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Item not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Item not found.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #getItem(String, String, Boolean, String, Boolean)} with default values for the remaining parameters. */
    public Object getItem(String itemName) {
        return getItem(itemName, null, null, null, null);
    }

    /** Like {@link #getItem(String, String, Boolean, String, Boolean)} with default values for the remaining parameters. */
    public Object getItem(String itemName, String metadata) {
        return getItem(itemName, metadata, null, null, null);
    }

    /** Like {@link #getItem(String, String, Boolean, String, Boolean)} with default values for the remaining parameters. */
    public Object getItem(String itemName, String metadata, Boolean recursive) {
        return getItem(itemName, metadata, recursive, null, null);
    }

    /** Like {@link #getItem(String, String, Boolean, String, Boolean)} with default values for the remaining parameters. */
    public Object getItem(String itemName, String metadata, Boolean recursive, String language) {
        return getItem(itemName, metadata, recursive, language, null);
    }

    /**
     * Like {@link #getItem(String, String, Boolean, String, Boolean)}, the optional parameters given by name,
     * e.g. {@code Map.of("metadata", …)}. Allowed: metadata, recursive, language, parents.
     */
    public Object getItem(String itemName, Map<String, ?> options) {
        Py.checkOptions(options, "getItem", "metadata", "recursive", "language", "parents");
        return getItem(itemName, Py.opt(options, "metadata", String.class), Py.opt(options, "recursive", Boolean.class), Py.opt(options, "language", String.class), Py.opt(options, "parents", Boolean.class));
    }

    /**
     * Adds a new item to the registry or updates the existing item.
     *
     * @param itemName: The name of the item.
     * @param itemData: The data of the item (Dictionary).
     * @param language: Optional; Language filter for headers "Accept-Language".
     *
     * @return A response object or confirmation that the item was successfully added or updated.
     */
    public Object addOrUpdateItem(String itemName, Map<String, Object> itemData, String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Content-Type", "application/json", "Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.put(("/items/" + Py.str(itemName)), Py.m(headers), Py.dumps(itemData), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 400)) {
                return Py.dict("error", "Payload invalid.");
            } else if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Item not found or name in path invalid.");
            } else if (Py.eq(status_code, 405)) {
                return Py.dict("error", "Item not editable.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 201)) {
            return Py.dict("message", "Item created.");
        } else if (Py.eq(status_code, 400)) {
            return Py.dict("error", "Payload invalid.");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Item not found or name in path invalid.");
        } else if (Py.eq(status_code, 405)) {
            return Py.dict("error", "Item not editable.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #addOrUpdateItem(String, Map, String)} with default values for the remaining parameters. */
    public Object addOrUpdateItem(String itemName, Map<String, Object> itemData) {
        return addOrUpdateItem(itemName, itemData, null);
    }

    /**
     * Sends a command to an item.
     *
     * @param itemName: The name of the item.
     * @param command: The command to be sent (e.g., ON, OFF).
     * @param source: Optional; Source of the command, shown in the event (openHAB 4.1+).
     *
     * @return A response object or confirmation that the command was successfully sent.
     */
    public Object sendCommand(String itemName, String command, String source) {
        Object response = null, status_code = null;
        try {
            response = this.client.post(("/items/" + Py.str(itemName)), Py.m(Py.dict("Content-Type", "text/plain")), Py.str(command), Py.m(Py.dict("source", source)));
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 400)) {
                return Py.dict("error", "Invalid command for this item.");
            } else if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Item not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Item not found.");
        } else if (Py.eq(status_code, 400)) {
            return Py.dict("error", "Invalid command for this item.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #sendCommand(String, String, String)} with default values for the remaining parameters. */
    public Object sendCommand(String itemName, String command) {
        return sendCommand(itemName, command, null);
    }

    /**
     * Updates the state of an item.
     *
     * @param itemName: The name of the item.
     * @param state: The state to be signaled for the item.
     *
     * @return A response object or confirmation that the state was successfully updated.
     */
    public Object postUpdate(String itemName, String state, String source) {
        return this.updateItemState(itemName, state, null, source);
    }

    /** Like {@link #postUpdate(String, String, String)} with default values for the remaining parameters. */
    public Object postUpdate(String itemName, String state) {
        return postUpdate(itemName, state, null);
    }

    /**
     * Removes an item from the registry.
     *
     * @param itemName: The name of the item.
     *
     * @return A response object or confirmation that the item was successfully deleted.
     */
    public Object deleteItem(String itemName) {
        Object response = null, status_code = null;
        try {
            response = this.client.delete(("/items/" + Py.str(itemName)), null, null, null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Item not found or item is not editable.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Item not found or item is not editable.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Adds a new member to a group item.
     *
     * @param itemName: The name of the group item.
     * @param memberItemName: The name of the member item.
     *
     * @return A response object or confirmation that the group member was successfully added.
     */
    public Object addGroupMember(String itemName, String memberItemName) {
        Object response = null, status_code = null;
        try {
            response = this.client.put(("/items/" + Py.str(itemName) + "/members/" + Py.str(memberItemName)), null, null, null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 405)) {
                return Py.dict("error", "Member item is not editable.");
            } else if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Item or member item not found or item is not of type group item.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Item or member item not found or item is not of type group item.");
        } else if (Py.eq(status_code, 405)) {
            return Py.dict("error", "Member item is not editable.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Removes an existing member from a group item.
     *
     * @param itemName: The name of the group item.
     * @param memberItemName: The name of the member item.
     *
     * @return A response object or confirmation that the group member was successfully removed.
     */
    public Object removeGroupMember(String itemName, String memberItemName) {
        Object response = null, status_code = null;
        try {
            response = this.client.delete(("/items/" + Py.str(itemName) + "/members/" + Py.str(memberItemName)), null, null, null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 405)) {
                return Py.dict("error", "Member item is not editable.");
            } else if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Item or member item not found or item is not of type group item.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Item or member item not found or item is not of type group item.");
        } else if (Py.eq(status_code, 405)) {
            return Py.dict("error", "Member item is not editable.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Adds metadata to an item.
     *
     * @param itemName: The name of the item.
     * @param namespace: The namespace of the metadata.
     * @param metadata: A dictionary containing the metadata.
     *
     * @return A response object or confirmation that the metadata was successfully added.
     */
    public Object addMetadata(String itemName, String namespace, Map<String, Object> metadata) {
        Object response = null, status_code = null;
        try {
            response = this.client.put(("/items/" + Py.str(itemName) + "/metadata/" + Py.str(namespace)), Py.m(Py.dict("Content-Type", "application/json")), Py.dumps(metadata), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 400)) {
                return Py.dict("error", "Metadata value empty.");
            } else if (Py.eq(status_code, 405)) {
                return Py.dict("error", "Metadata not editable.");
            } else if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Item not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 201)) {
            return Py.dict("message", "Created.");
        } else if (Py.eq(status_code, 400)) {
            return Py.dict("error", "Metadata value empty.");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Item not found.");
        } else if (Py.eq(status_code, 405)) {
            return Py.dict("error", "Metadata not editable.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Removes metadata from an item.
     *
     * @param itemName: The name of the item.
     * @param namespace: The namespace of the metadata.
     *
     * @return A response object or confirmation that the metadata was successfully removed.
     */
    public Object removeMetadata(String itemName, String namespace) {
        Object response = null, status_code = null;
        try {
            response = this.client.delete(("/items/" + Py.str(itemName) + "/metadata/" + Py.str(namespace)), null, null, null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 405)) {
                return Py.dict("error", "Meta data not editable.");
            } else if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Item not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Item not found.");
        } else if (Py.eq(status_code, 405)) {
            return Py.dict("error", "Meta data not editable.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Gets the namespaces of an item.
     *
     * @param itemName: The name of the item.
     * @param language: Optional; Language filter for headers "Accept-Language".
     *
     * @return A list of namespaces associated with the item.
     */
    public Object getMetadataNamespaces(String itemName, String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.get(("/items/" + Py.str(itemName) + "/metadata/namespaces"), Py.m(headers), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Item not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Item not found.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #getMetadataNamespaces(String, String)} with default values for the remaining parameters. */
    public Object getMetadataNamespaces(String itemName) {
        return getMetadataNamespaces(itemName, null);
    }

    /**
     * Gets the item that defines the requested semantics of an item.
     *
     * @param itemName: The name of the item.
     * @param semanticClass: The requested semantic class.
     * @param language: Optional; Language filter for headers "Accept-Language".
     *
     * @return A dictionary containing the semantic item data.
     */
    public Object getSemanticItem(String itemName, String semanticClass, String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.get(("/items/" + Py.str(itemName) + "/semantic/" + Py.str(semanticClass)), Py.m(headers), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Item not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Item not found.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #getSemanticItem(String, String, String)} with default values for the remaining parameters. */
    public Object getSemanticItem(String itemName, String semanticClass) {
        return getSemanticItem(itemName, semanticClass, null);
    }

    /**
     * Gets the state of an item.
     *
     * @param itemName: The name of the item.
     *
     * @return A dictionary containing the current state of the item.
     */
    public Object getItemState(String itemName) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Accept", "text/plain");
        try {
            response = this.client.get(("/items/" + Py.str(itemName) + "/state"), Py.m(headers), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Item not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Item not found.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Updates the state of an item.
     *
     * @param itemName: The name of the item.
     * @param state: The new state of the item.
     * @param language: Optional; Language filter for headers "Accept-Language".
     *
     * @return A response object or confirmation that the state was successfully updated.
     */
    public Object updateItemState(String itemName, String state, String language, String source) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Content-Type", "text/plain");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.put(("/items/" + Py.str(itemName) + "/state"), Py.m(headers), Py.str(state), Py.m(Py.dict("source", source)));
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 400)) {
                return Py.dict("error", "Invalid state for this item.");
            } else if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Item not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 202)) {
            return Py.dict("message", "Accepted.");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Item not found.");
        } else if (Py.eq(status_code, 400)) {
            return Py.dict("error", "Invalid state for this item.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #updateItemState(String, String, String, String)} with default values for the remaining parameters. */
    public Object updateItemState(String itemName, String state) {
        return updateItemState(itemName, state, null, null);
    }

    /** Like {@link #updateItemState(String, String, String, String)} with default values for the remaining parameters. */
    public Object updateItemState(String itemName, String state, String language) {
        return updateItemState(itemName, state, language, null);
    }

    /**
     * Like {@link #updateItemState(String, String, String, String)}, the optional parameters given by name,
     * e.g. {@code Map.of("language", …)}. Allowed: language, source.
     */
    public Object updateItemState(String itemName, String state, Map<String, ?> options) {
        Py.checkOptions(options, "updateItemState", "language", "source");
        return updateItemState(itemName, state, Py.opt(options, "language", String.class), Py.opt(options, "source", String.class));
    }

    /**
     * Adds a tag to an item.
     *
     * @param itemName: The name of the item.
     * @param tag: The tag to be added.
     *
     * @return A response object or confirmation that the tag was successfully added.
     */
    public Object addTag(String itemName, String tag) {
        Object response = null, status_code = null;
        try {
            response = this.client.put(("/items/" + Py.str(itemName) + "/tags/" + Py.str(tag)), null, null, null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 405)) {
                return Py.dict("error", "Item not editable.");
            } else if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Item not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Item not found.");
        } else if (Py.eq(status_code, 405)) {
            return Py.dict("error", "Item not editable.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Removes a tag from an item.
     *
     * @param itemName: The name of the item.
     * @param tag: The tag to be removed.
     *
     * @return A response object or confirmation that the tag was successfully removed.
     */
    public Object removeTag(String itemName, String tag) {
        Object response = null, status_code = null;
        try {
            response = this.client.delete(("/items/" + Py.str(itemName) + "/tags/" + Py.str(tag)), null, null, null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 405)) {
                return Py.dict("error", "Item not editable.");
            } else if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Item not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Item not found.");
        } else if (Py.eq(status_code, 405)) {
            return Py.dict("error", "Item not editable.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Remove unused/orphaned metadata.
     *
     * @return A response object or confirmation that orphaned metadata was successfully purged.
     */
    public Object purgeOrphanedMetadata() {
        Object response = null, status_code = null;
        try {
            response = this.client.post("/items/metadata/purge", null, null, null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (!Py.eq(status_code, 200)) {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }
}
