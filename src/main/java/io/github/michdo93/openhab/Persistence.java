package io.github.michdo93.openhab;

import java.util.Map;
import static io.github.michdo93.openhab.OpenHABClient.headers;
import static io.github.michdo93.openhab.OpenHABClient.params;

/** openHAB Persistence REST API – /rest/persistence */
public class Persistence {

    private final OpenHABClient client;

    public Persistence(OpenHABClient client) { this.client = client; }

    /** GET /rest/persistence – list persistence services */
    public Object getServices() throws OpenHABException {
        return client.get("/persistence", headers("Accept", "application/json"), null);
    }

    /**
     * GET /rest/persistence/items
     * List items that are being persisted by the given service.
     */
    public Object getItems() throws OpenHABException {
        return getItems(null);
    }

    public Object getItems(String serviceId) throws OpenHABException {
        return client.get("/persistence/items", headers("Accept", "application/json"),
                params("serviceId", serviceId));
    }

    /**
     * GET /rest/persistence/items/{itemname}
     * Query historical data for an item.
     *
     * @param itemName   item name
     * @param serviceId  persistence service id (may be null → default service)
     * @param startTime  ISO-8601 start time (may be null)
     * @param endTime    ISO-8601 end time (may be null)
     * @param page       page number (1-based, may be null)
     * @param pageLength items per page (may be null)
     * @param boundary   include boundary values (may be null)
     */
    public Object getItemPersistenceData(String itemName, String serviceId,
                                          String startTime, String endTime,
                                          Integer page, Integer pageLength,
                                          Boolean boundary) throws OpenHABException {
        return client.get("/persistence/items/" + itemName,
                headers("Accept", "application/json"),
                params("serviceId",  serviceId,
                       "starttime",  startTime,
                       "endtime",    endTime,
                       "page",       page != null ? String.valueOf(page) : null,
                       "pagelength", pageLength != null ? String.valueOf(pageLength) : null,
                       "boundary",   boundary != null ? String.valueOf(boundary) : null));
    }

    /** Convenience – query without time range. */
    public Object getItemPersistenceData(String itemName) throws OpenHABException {
        return getItemPersistenceData(itemName, null, null, null, null, null, null);
    }

    /**
     * PUT /rest/persistence/items/{itemname}
     * Store a value for an item at a specific timestamp.
     */
    public Object storeItemData(String itemName, String time,
                                String state, String serviceId) throws OpenHABException {
        return client.put("/persistence/items/" + itemName,
                headers("Content-Type", "application/json", "Accept", "application/json"),
                "{\"time\":\"" + time + "\",\"state\":\"" + state + "\"}",
                params("serviceId", serviceId));
    }

    /**
     * DELETE /rest/persistence/items/{itemname}
     * Delete historical data for an item in the given time range.
     */
    public Object deleteItemData(String itemName, String startTime,
                                  String endTime, String serviceId) throws OpenHABException {
        return client.delete("/persistence/items/" + itemName,
                headers("Accept", "application/json"), null,
                params("serviceId", serviceId,
                       "starttime", startTime,
                       "endtime",   endTime));
    }
}
