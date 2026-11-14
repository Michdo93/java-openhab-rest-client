package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;

/**
 * <p>Generated from Persistence.py of python-openhab-rest-client (tools/py2java.py).
 */
@SuppressWarnings({"unused", "unchecked"})
public class Persistence {

    private final OpenHABClient client;

    /**
     * Initializes the Persistence class with an OpenHABClient object.
     *
     * @param client an instance of OpenHABClient that is used for REST-API communication
     */
    public Persistence(OpenHABClient client) {
        this.client = client;
    }

    /**
     * Gets a list of persistence services.
     *
     * @return A list of persistence services with IDs, labels, and types.
     */
    public Object getServices(String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.get("/persistence", Py.m(headers), null);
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

    /** Like {@link #getServices(String)} with default values for the remaining parameters. */
    public Object getServices() {
        return getServices(null);
    }

    /**
     * Gets a persistence service configuration.
     *
     * @param serviceID: The ID of the persistence service.
     *
     * @return The configuration of the service.
     */
    public Object getServiceConfiguration(String serviceID) {
        Object response = null, status_code = null;
        try {
            response = this.client.get(("/persistence/" + Py.str(serviceID)), Py.m(Py.dict("Accept", "application/json")), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Service configuration not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Service configuration not found.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Sets a persistence service configuration.
     *
     * @param serviceID: The ID of the persistence service.
     * @param config: The configuration data.
     *
     * @return The response from the API after modification.
     */
    public Object setServiceConfiguration(String serviceID, Map<String, Object> config) {
        Object response = null, status_code = null;
        try {
            Py.set(config, "serviceId", serviceID);
            response = this.client.put(("/persistence/" + Py.str(serviceID)), Py.m(Py.dict("Content-Type", "application/json", "Accept", "application/json")), Py.dumps(config), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 400)) {
                return Py.dict("error", "Payload invalid.");
            } else if (Py.eq(status_code, 405)) {
                return Py.dict("error", "PersistenceServiceConfiguration not editable.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 201)) {
            return Py.dict("message", "PersistenceServiceConfiguration created.");
        } else if (Py.eq(status_code, 400)) {
            return Py.dict("error", "Payload invalid.");
        } else if (Py.eq(status_code, 405)) {
            return Py.dict("error", "PersistenceServiceConfiguration not editable.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Deletes a persistence service configuration.
     *
     * @param serviceID: The ID of the persistence service.
     *
     * @return The response from the API after deleting the configuration.
     */
    public Object deleteServiceConfiguration(String serviceID) {
        Object response = null, status_code = null;
        try {
            response = this.client.delete(("/persistence/" + Py.str(serviceID)), null, null, null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 400)) {
                return Py.dict("error", "Payload invalid.");
            } else if (Py.eq(status_code, 405)) {
                return Py.dict("error", "PersistenceServiceConfiguration not editable.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 400)) {
            return Py.dict("error", "Payload invalid.");
        } else if (Py.eq(status_code, 405)) {
            return Py.dict("error", "PersistenceServiceConfiguration not editable.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Gets a list of items available via a specific persistence service.
     *
     * @param serviceID: Optional; The ID of the persistence service (default service if omitted).
     * @param itemName: Optional; Only return information for this item.
     *
     * @return A list of items with their last and earliest timestamps.
     */
    public Object getItemsFromService(String serviceID, String itemName) {
        Object response = null, status_code = null;
        try {
            response = this.client.get("/persistence/items", Py.m(Py.dict("Accept", "application/json")), Py.m(Py.dict("serviceId", serviceID, "itemName", itemName)));
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Unknown persistence service.");
            }
            if (Py.eq(status_code, 405)) {
                return Py.dict("error", "The persistence service does not provide item information.");
            }
            return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #getItemsFromService(String, String)} with default values for the remaining parameters. */
    public Object getItemsFromService() {
        return getItemsFromService(null, null);
    }

    /** Like {@link #getItemsFromService(String, String)} with default values for the remaining parameters. */
    public Object getItemsFromService(String serviceID) {
        return getItemsFromService(serviceID, null);
    }

    /**
     * Like {@link #getItemsFromService(String, String)}, the optional parameters given by name,
     * e.g. {@code Map.of("serviceID", …)}. Allowed: serviceID, itemName.
     */
    public Object getItemsFromService(Map<String, ?> options) {
        Py.checkOptions(options, "getItemsFromService", "serviceID", "itemName");
        return getItemsFromService(Py.opt(options, "serviceID", String.class), Py.opt(options, "itemName", String.class));
    }

    /**
     * Gets item persistence data from the persistence service.
     *
     * @param itemName: The name of the item.
     * @param serviceID: Optional; The ID of the persistence service. If omitted, the default service is used.
     * @param startTime: Optional; Start time (ISO 8601, e.g. "2026-10-30T00:00:00.000Z"). Defaults to 1 day before `endTime`.
     * @param endTime: Optional; End time (ISO 8601). Defaults to the current time.
     * @param page: Optional; Page number, starting at 0. Paging is only active if `pageLength` is set as well.
     * @param pageLength: Optional; Number of data points per page. Without it, all data points are returned.
     * @param boundary: Optional; Also return the values just before and after the time range (default: False).
     * @param itemState: Optional; Add the current item state at the end of the series (default: False).
     * @param displayState: Optional; Add a formatted display state to every data point (openHAB 5.0+).
     * @param language: Optional; Value for the "Accept-Language" header.
     *
     * @return The retrieved data points of the item.
     */
    public Object getItemPersistenceData(String itemName, String serviceID, String startTime, String endTime, Integer page, Integer pageLength, Boolean boundary, Boolean itemState, Boolean displayState, String language) {
        if (boundary == null) {
            boundary = false;
        }
        if (itemState == null) {
            itemState = false;
        }
        Object page_ = page;
        Object headers = null, response = null, status_code = null;
        if (Py.truthy(Py.and((pageLength != null), (page_ == null)))) {
            page_ = 0;
        }
        headers = Py.dict("Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.get(("/persistence/items/" + Py.str(itemName)), Py.m(headers), Py.m(Py.dict("serviceId", serviceID, "starttime", startTime, "endtime", endTime, "page", page_, "pagelength", pageLength, "boundary", boundary, "itemState", itemState, "displayState", displayState)));
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Unknown Item or persistence service.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Unknown Item or persistence service.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #getItemPersistenceData(String, String, String, String, Integer, Integer, Boolean, Boolean, Boolean, String)} with default values for the remaining parameters. */
    public Object getItemPersistenceData(String itemName) {
        return getItemPersistenceData(itemName, null, null, null, null, null, null, null, null, null);
    }

    /** Like {@link #getItemPersistenceData(String, String, String, String, Integer, Integer, Boolean, Boolean, Boolean, String)} with default values for the remaining parameters. */
    public Object getItemPersistenceData(String itemName, String serviceID) {
        return getItemPersistenceData(itemName, serviceID, null, null, null, null, null, null, null, null);
    }

    /** Like {@link #getItemPersistenceData(String, String, String, String, Integer, Integer, Boolean, Boolean, Boolean, String)} with default values for the remaining parameters. */
    public Object getItemPersistenceData(String itemName, String serviceID, String startTime) {
        return getItemPersistenceData(itemName, serviceID, startTime, null, null, null, null, null, null, null);
    }

    /** Like {@link #getItemPersistenceData(String, String, String, String, Integer, Integer, Boolean, Boolean, Boolean, String)} with default values for the remaining parameters. */
    public Object getItemPersistenceData(String itemName, String serviceID, String startTime, String endTime) {
        return getItemPersistenceData(itemName, serviceID, startTime, endTime, null, null, null, null, null, null);
    }

    /** Like {@link #getItemPersistenceData(String, String, String, String, Integer, Integer, Boolean, Boolean, Boolean, String)} with default values for the remaining parameters. */
    public Object getItemPersistenceData(String itemName, String serviceID, String startTime, String endTime, Integer page) {
        return getItemPersistenceData(itemName, serviceID, startTime, endTime, page, null, null, null, null, null);
    }

    /** Like {@link #getItemPersistenceData(String, String, String, String, Integer, Integer, Boolean, Boolean, Boolean, String)} with default values for the remaining parameters. */
    public Object getItemPersistenceData(String itemName, String serviceID, String startTime, String endTime, Integer page, Integer pageLength) {
        return getItemPersistenceData(itemName, serviceID, startTime, endTime, page, pageLength, null, null, null, null);
    }

    /** Like {@link #getItemPersistenceData(String, String, String, String, Integer, Integer, Boolean, Boolean, Boolean, String)} with default values for the remaining parameters. */
    public Object getItemPersistenceData(String itemName, String serviceID, String startTime, String endTime, Integer page, Integer pageLength, Boolean boundary) {
        return getItemPersistenceData(itemName, serviceID, startTime, endTime, page, pageLength, boundary, null, null, null);
    }

    /** Like {@link #getItemPersistenceData(String, String, String, String, Integer, Integer, Boolean, Boolean, Boolean, String)} with default values for the remaining parameters. */
    public Object getItemPersistenceData(String itemName, String serviceID, String startTime, String endTime, Integer page, Integer pageLength, Boolean boundary, Boolean itemState) {
        return getItemPersistenceData(itemName, serviceID, startTime, endTime, page, pageLength, boundary, itemState, null, null);
    }

    /** Like {@link #getItemPersistenceData(String, String, String, String, Integer, Integer, Boolean, Boolean, Boolean, String)} with default values for the remaining parameters. */
    public Object getItemPersistenceData(String itemName, String serviceID, String startTime, String endTime, Integer page, Integer pageLength, Boolean boundary, Boolean itemState, Boolean displayState) {
        return getItemPersistenceData(itemName, serviceID, startTime, endTime, page, pageLength, boundary, itemState, displayState, null);
    }

    /**
     * Like {@link #getItemPersistenceData(String, String, String, String, Integer, Integer, Boolean, Boolean, Boolean, String)}, the optional parameters given by name,
     * e.g. {@code Map.of("serviceID", …)}. Allowed: serviceID, startTime, endTime, page, pageLength, boundary, itemState, displayState, language.
     */
    public Object getItemPersistenceData(String itemName, Map<String, ?> options) {
        Py.checkOptions(options, "getItemPersistenceData", "serviceID", "startTime", "endTime", "page", "pageLength", "boundary", "itemState", "displayState", "language");
        return getItemPersistenceData(itemName, Py.opt(options, "serviceID", String.class), Py.opt(options, "startTime", String.class), Py.opt(options, "endTime", String.class), Py.opt(options, "page", Integer.class), Py.opt(options, "pageLength", Integer.class), Py.opt(options, "boundary", Boolean.class), Py.opt(options, "itemState", Boolean.class), Py.opt(options, "displayState", Boolean.class), Py.opt(options, "language", String.class));
    }

    /**
     * Like {@link #getItemPersistenceData(String, String, String, String, Integer, Integer, Boolean, Boolean, Boolean, String)}, the optional parameters given by name,
     * e.g. {@code Map.of("startTime", …)}. Allowed: startTime, endTime, page, pageLength, boundary, itemState, displayState, language.
     */
    public Object getItemPersistenceData(String itemName, String serviceID, Map<String, ?> options) {
        Py.checkOptions(options, "getItemPersistenceData", "startTime", "endTime", "page", "pageLength", "boundary", "itemState", "displayState", "language");
        return getItemPersistenceData(itemName, serviceID, Py.opt(options, "startTime", String.class), Py.opt(options, "endTime", String.class), Py.opt(options, "page", Integer.class), Py.opt(options, "pageLength", Integer.class), Py.opt(options, "boundary", Boolean.class), Py.opt(options, "itemState", Boolean.class), Py.opt(options, "displayState", Boolean.class), Py.opt(options, "language", String.class));
    }

    /**
     * Stores item persistence data into the persistence service.
     *
     * @param serviceID: The ID of the persistence service.
     * @param itemName: The name of the item.
     * @param time: The time of the storage.
     * @param state: The state of the item to be stored.
     *
     * @return The response from the API after storing the data.
     */
    public Object storeItemData(String itemName, String time, String state, String serviceID) {
        Object response = null, status_code = null;
        try {
            response = this.client.put(("/persistence/items/" + Py.str(itemName)), null, null, Py.m(Py.dict("serviceId", serviceID, "time", time, "state", state)));
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Unknown Item or persistence service.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Unknown Item or persistence service.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #storeItemData(String, String, String, String)} with default values for the remaining parameters. */
    public Object storeItemData(String itemName, String time, String state) {
        return storeItemData(itemName, time, state, null);
    }

    /**
     * Deletes item persistence data from a specific persistence service in a given time range.
     *
     * @param serviceID: The ID of the persistence service.
     * @param itemName: The name of the item.
     * @param startTime: The start time of the data to be deleted.
     * @param endTime: The end time of the data to be deleted.
     *
     * @return The response from the API after deleting the data.
     */
    public Object deleteItemData(String itemName, String startTime, String endTime, String serviceID) {
        Object response = null, status_code = null;
        try {
            response = this.client.delete(("/persistence/items/" + Py.str(itemName)), Py.m(Py.dict("Accept", "application/json")), null, Py.m(Py.dict("serviceId", serviceID, "starttime", startTime, "endtime", endTime)));
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 400)) {
                return Py.dict("error", ("Invalid filter parameters or service not modifiable: " + Py.str(Py.str(err))));
            } else if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Unknown persistence service.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Unknown persistence service.");
        } else if (Py.eq(status_code, 400)) {
            return Py.dict("error", "Invalid filter parameters.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }
}
