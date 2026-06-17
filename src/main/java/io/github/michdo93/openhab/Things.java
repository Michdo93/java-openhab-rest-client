package io.github.michdo93.openhab;

import java.util.Map;
import static io.github.michdo93.openhab.OpenHABClient.*;

/** openHAB Things REST API. */
public class Things {

    private final OpenHABClient client;

    public Things(OpenHABClient client) { this.client = client; }

    public Object getThings() throws OpenHABException { return getThings(false, false, null); }

    public Object getThings(boolean summary, boolean staticDataOnly,
                            String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/things", h, params(
                "summary",        String.valueOf(summary),
                "staticDataOnly", String.valueOf(staticDataOnly)));
    }

    public Object createThing(String thingDataJson) throws OpenHABException {
        return createThing(thingDataJson, null);
    }

    public Object createThing(String thingDataJson, String language) throws OpenHABException {
        Map<String, String> h = headers("Content-Type", "application/json", "Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.post("/things", h, thingDataJson, null);
    }

    public Object getThing(String thingUID) throws OpenHABException { return getThing(thingUID, null); }

    public Object getThing(String thingUID, String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/things/" + thingUID, h, null);
    }

    public Object updateThing(String thingUID, String thingDataJson) throws OpenHABException {
        return updateThing(thingUID, thingDataJson, null);
    }

    public Object updateThing(String thingUID, String thingDataJson,
                              String language) throws OpenHABException {
        Map<String, String> h = headers("Content-Type", "application/json", "Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.put("/things/" + thingUID, h, thingDataJson, null);
    }

    public Object deleteThing(String thingUID) throws OpenHABException { return deleteThing(thingUID, false, null); }

    public Object deleteThing(String thingUID, boolean force, String language) throws OpenHABException {
        Map<String, String> h = new java.util.HashMap<>();
        if (language != null) h.put("Accept-Language", language);
        return client.delete("/things/" + thingUID, h, null, params("force", String.valueOf(force)));
    }

    public Object updateThingConfiguration(String thingUID, String configJson) throws OpenHABException {
        return updateThingConfiguration(thingUID, configJson, null);
    }

    public Object updateThingConfiguration(String thingUID, String configJson,
                                           String language) throws OpenHABException {
        Map<String, String> h = headers("Content-Type", "application/json", "Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.put("/things/" + thingUID + "/config", h, configJson, null);
    }

    public Object getThingConfigStatus(String thingUID) throws OpenHABException {
        return getThingConfigStatus(thingUID, null);
    }

    public Object getThingConfigStatus(String thingUID, String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/things/" + thingUID + "/config/status", h, null);
    }

    public Object setThingStatus(String thingUID, boolean enabled) throws OpenHABException {
        return setThingStatus(thingUID, enabled, null);
    }

    public Object setThingStatus(String thingUID, boolean enabled,
                                 String language) throws OpenHABException {
        Map<String, String> h = headers("Content-Type", "text/plain");
        if (language != null) h.put("Accept-Language", language);
        return client.put("/things/" + thingUID + "/enable", h, String.valueOf(enabled), null);
    }

    public Object enableThing(String thingUID)  throws OpenHABException { return setThingStatus(thingUID, true); }
    public Object disableThing(String thingUID) throws OpenHABException { return setThingStatus(thingUID, false); }

    public Object updateThingFirmware(String thingUID,
                                      String firmwareVersion) throws OpenHABException {
        return updateThingFirmware(thingUID, firmwareVersion, null);
    }

    public Object updateThingFirmware(String thingUID, String firmwareVersion,
                                      String language) throws OpenHABException {
        Map<String, String> h = headers("Content-Type", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.put("/things/" + thingUID + "/firmware/" + firmwareVersion, h, null, null);
    }

    public Object getThingFirmwareStatus(String thingUID) throws OpenHABException {
        return getThingFirmwareStatus(thingUID, null);
    }

    public Object getThingFirmwareStatus(String thingUID, String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/things/" + thingUID + "/firmware/status", h, null);
    }

    public Object getThingFirmwares(String thingUID) throws OpenHABException {
        return getThingFirmwares(thingUID, null);
    }

    public Object getThingFirmwares(String thingUID, String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/things/" + thingUID + "/firmwares", h, null);
    }

    public Object getThingStatus(String thingUID) throws OpenHABException {
        return getThingStatus(thingUID, null);
    }

    public Object getThingStatus(String thingUID, String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/things/" + thingUID + "/status", h, null);
    }
}
