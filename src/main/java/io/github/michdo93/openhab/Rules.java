package io.github.michdo93.openhab;

import java.util.Map;
import static io.github.michdo93.openhab.OpenHABClient.*;

/** openHAB Rules REST API. */
public class Rules {

    private final OpenHABClient client;

    public Rules(OpenHABClient client) { this.client = client; }

    public Object getRules() throws OpenHABException { return getRules(null, null, false, false); }

    public Object getRules(String prefix, String tags,
                           boolean summary, boolean staticDataOnly) throws OpenHABException {
        return client.get("/rules", headers("Accept", "application/json"),
                params("prefix", prefix, "tags", tags,
                       "summary", String.valueOf(summary),
                       "staticDataOnly", String.valueOf(staticDataOnly)));
    }

    public Object createRule(String ruleDataJson) throws OpenHABException {
        return client.post("/rules", headers("Content-Type", "application/json"), ruleDataJson, null);
    }

    public Object getRule(String ruleUID) throws OpenHABException {
        return client.get("/rules/" + ruleUID);
    }

    public Object updateRule(String ruleUID, String ruleDataJson) throws OpenHABException {
        return client.put("/rules/" + ruleUID,
                headers("Content-Type", "application/json"), ruleDataJson, null);
    }

    public Object deleteRule(String ruleUID) throws OpenHABException {
        return client.delete("/rules/" + ruleUID);
    }

    public Object getModule(String ruleUID, String moduleCategory,
                            String moduleID) throws OpenHABException {
        return client.get("/rules/" + ruleUID + "/" + moduleCategory + "/" + moduleID);
    }

    public Object getModuleConfig(String ruleUID, String moduleCategory,
                                  String moduleID) throws OpenHABException {
        return client.get("/rules/" + ruleUID + "/" + moduleCategory + "/" + moduleID + "/config");
    }

    public Object getModuleConfigParam(String ruleUID, String moduleCategory,
                                       String moduleID, String param) throws OpenHABException {
        return client.get("/rules/" + ruleUID + "/" + moduleCategory + "/" + moduleID + "/config/" + param);
    }

    public Object setModuleConfigParam(String ruleUID, String moduleCategory,
                                       String moduleID, String param,
                                       String value) throws OpenHABException {
        return client.put("/rules/" + ruleUID + "/" + moduleCategory + "/" + moduleID + "/config/" + param,
                headers("Content-Type", "text/plain"), value, null);
    }

    public Object getActions(String ruleUID)    throws OpenHABException { return client.get("/rules/" + ruleUID + "/actions"); }
    public Object getConditions(String ruleUID) throws OpenHABException { return client.get("/rules/" + ruleUID + "/conditions"); }
    public Object getTriggers(String ruleUID)   throws OpenHABException { return client.get("/rules/" + ruleUID + "/triggers"); }
    public Object getConfiguration(String ruleUID) throws OpenHABException { return client.get("/rules/" + ruleUID + "/config"); }

    public Object updateConfiguration(String ruleUID, String configJson) throws OpenHABException {
        return client.put("/rules/" + ruleUID + "/config",
                headers("Content-Type", "application/json"), configJson, null);
    }

    public Object setRuleState(String ruleUID, boolean enable) throws OpenHABException {
        return client.post("/rules/" + ruleUID + "/enable",
                headers("Content-Type", "text/plain"), String.valueOf(enable), null);
    }

    public Object enable(String ruleUID)  throws OpenHABException { return setRuleState(ruleUID, true); }
    public Object disable(String ruleUID) throws OpenHABException { return setRuleState(ruleUID, false); }

    public Object runNow(String ruleUID) throws OpenHABException { return runNow(ruleUID, null); }

    public Object runNow(String ruleUID, String contextJson) throws OpenHABException {
        Map<String, String> h = contextJson != null
                ? headers("Content-Type", "application/json")
                : new java.util.HashMap<>();
        return client.post("/rules/" + ruleUID + "/runnow", h, contextJson, null);
    }

    public Object simulateSchedule(String fromTime, String untilTime) throws OpenHABException {
        return client.get("/rules/schedule/simulations", null, params("from", fromTime, "until", untilTime));
    }
}
