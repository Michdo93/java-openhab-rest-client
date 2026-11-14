package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;

/**
 * <p>Generated from Rules.py of python-openhab-rest-client (tools/py2java.py).
 */
@SuppressWarnings({"unused", "unchecked"})
public class Rules {

    private final OpenHABClient client;

    /**
     * Initializes the Rules class with an OpenHABClient object.
     *
     * @param client an instance of OpenHABClient that is used for REST-API communication
     */
    public Rules(OpenHABClient client) {
        this.client = client;
    }

    /**
     * Get available rules, optionally filtered by tags and/or prefix.
     *
     * @param prefix: Optional prefix to filter the results.
     * @param tags: Optional tag array to filter the results.
     * @param summary: If true, only summary fields will be returned.
     * @param staticDataOnly: If true, only static data will be returned.
     *
     * @return A list of rules (JSON objects).
     */
    public Object getRules(String prefix, Object tags, Boolean summary, Boolean staticDataOnly) {
        if (summary == null) {
            summary = false;
        }
        if (staticDataOnly == null) {
            staticDataOnly = false;
        }
        Object response = null, status_code = null;
        try {
            response = this.client.get("/rules", Py.m(Py.dict("Accept", "application/json")), Py.m(Py.dict("prefix", prefix, "tags", tags, "summary", summary, "staticDataOnly", staticDataOnly)));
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

    /** Like {@link #getRules(String, Object, Boolean, Boolean)} with default values for the remaining parameters. */
    public Object getRules() {
        return getRules(null, null, null, null);
    }

    /** Like {@link #getRules(String, Object, Boolean, Boolean)} with default values for the remaining parameters. */
    public Object getRules(String prefix) {
        return getRules(prefix, null, null, null);
    }

    /** Like {@link #getRules(String, Object, Boolean, Boolean)} with default values for the remaining parameters. */
    public Object getRules(String prefix, Object tags) {
        return getRules(prefix, tags, null, null);
    }

    /** Like {@link #getRules(String, Object, Boolean, Boolean)} with default values for the remaining parameters. */
    public Object getRules(String prefix, Object tags, Boolean summary) {
        return getRules(prefix, tags, summary, null);
    }

    /**
     * Like {@link #getRules(String, Object, Boolean, Boolean)}, the optional parameters given by name,
     * e.g. {@code Map.of("prefix", …)}. Allowed: prefix, tags, summary, staticDataOnly.
     */
    public Object getRules(Map<String, ?> options) {
        Py.checkOptions(options, "getRules", "prefix", "tags", "summary", "staticDataOnly");
        return getRules(Py.opt(options, "prefix", String.class), (Object) options.get("tags"), Py.opt(options, "summary", Boolean.class), Py.opt(options, "staticDataOnly", Boolean.class));
    }

    /**
     * Creates a rule.
     *
     * @param ruleData: The rule data to be created (as a dictionary).
     *
     * @return The created rule (JSON).
     */
    public Object createRule(Map<String, Object> ruleData) {
        Object location = null, response = null, status_code = null;
        try {
            response = this.client.post("/rules", Py.m(Py.dict("Content-Type", "application/json")), Py.dumps(ruleData), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
                location = Py.getOr(response, "location", null);
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 400)) {
                return Py.dict("error", "Creation refused: Missing required parameter.");
            } else if (Py.eq(status_code, 409)) {
                return Py.dict("error", "Creation refused: Rule with the same UID already exists.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 201)) {
            return Py.dict("message", "Rule successfully created.", "location", (Py.truthy(location) ? (Object) location : (Object) "No Location headers provided."));
        } else if (Py.eq(status_code, 400)) {
            return Py.dict("error", "Creation refused: Missing required parameter.");
        } else if (Py.eq(status_code, 409)) {
            return Py.dict("error", "Creation refused: Rule with the same UID already exists.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Gets the rule corresponding to the given UID.
     *
     * @param ruleUID: The UID of the rule to retrieve.
     *
     * @return The rule object (JSON).
     */
    public Object getRule(String ruleUID) {
        Object response = null, status_code = null;
        try {
            response = this.client.get(("/rules/" + Py.str(ruleUID)), Py.m(Py.dict("Accept", "application/json")), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Rule not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Rule not found.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Updates an existing rule corresponding to the given UID.
     *
     * @param ruleUID: The UID of the rule to update.
     * @param ruleData: The new rule data (as a dictionary).
     *
     * @return The updated rule (JSON).
     */
    public Object updateRule(String ruleUID, Map<String, Object> ruleData) {
        Object response = null, status_code = null;
        try {
            response = this.client.put(("/rules/" + Py.str(ruleUID)), Py.m(Py.dict("Content-Type", "application/json")), Py.dumps(ruleData), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Rule corresponding to the given UID was not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Rule corresponding to the given UID was not found.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Removes an existing rule corresponding to the given UID.
     *
     * @param ruleUID: The UID of the rule to delete.
     *
     * @return The API response (status code).
     */
    public Object deleteRule(String ruleUID) {
        Object response = null, status_code = null;
        try {
            response = this.client.delete(("/rules/" + Py.str(ruleUID)), null, null, null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Rule corresponding to the given UID was not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Rule corresponding to the given UID was not found.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Gets the rule's module corresponding to the given category and ID.
     *
     * @param ruleUID: The UID of the rule.
     * @param moduleCategory: The category of the module.
     * @param moduleID: The ID of the module.
     *
     * @return The module (JSON).
     */
    public Object getModule(String ruleUID, String moduleCategory, String moduleID) {
        Object response = null, status_code = null;
        try {
            response = this.client.get(("/rules/" + Py.str(ruleUID) + "/" + Py.str(moduleCategory) + "/" + Py.str(moduleID)), Py.m(Py.dict("Accept", "application/json")), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Rule corresponding to the given UID was not found or does not have a module with such Category and ID.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Rule corresponding to the given UID was not found or does not have a module with such Category and ID.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Gets the module's configuration.
     *
     * @param ruleUID: The UID of the rule.
     * @param moduleCategory: The category of the module.
     * @param moduleID: The ID of the module.
     *
     * @return The module configuration (JSON).
     */
    public Object getModuleConfig(String ruleUID, String moduleCategory, String moduleID) {
        Object response = null, status_code = null;
        try {
            response = this.client.get(("/rules/" + Py.str(ruleUID) + "/" + Py.str(moduleCategory) + "/" + Py.str(moduleID) + "/config"), Py.m(Py.dict("Accept", "application/json")), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Rule corresponding to the given UID was not found or does not have a module with such Category and ID.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Rule corresponding to the given UID was not found or does not have a module with such Category and ID.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Gets the module's configuration parameter.
     *
     * @param ruleUID: The UID of the rule.
     * @param moduleCategory: The category of the module.
     * @param moduleID: The ID of the module.
     * @param param: The name of the configuration parameter.
     *
     * @return The configuration parameter value (JSON).
     */
    public Object getModuleConfigParam(String ruleUID, String moduleCategory, String moduleID, String param) {
        Object response = null, status_code = null;
        try {
            response = this.client.get(("/rules/" + Py.str(ruleUID) + "/" + Py.str(moduleCategory) + "/" + Py.str(moduleID) + "/config/" + Py.str(param)), Py.m(Py.dict("Accept", "text/plain")), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Rule corresponding to the given UID was not found or does not have a module with such Category and ID.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Rule corresponding to the given UID was not found or does not have a module with such Category and ID.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Sets the module's configuration parameter value.
     *
     * @param ruleUID: The UID of the rule.
     * @param moduleCategory: The category of the module.
     * @param moduleID: The ID of the module.
     * @param param: The name of the configuration parameter.
     * @param value: The value to set for the configuration parameter.
     *
     * @return The API response (status code).
     */
    public Object setModuleConfigParam(String ruleUID, String moduleCategory, String moduleID, String param, String value) {
        Object response = null, status_code = null;
        try {
            response = this.client.put(("/rules/" + Py.str(ruleUID) + "/" + Py.str(moduleCategory) + "/" + Py.str(moduleID) + "/config/" + Py.str(param)), Py.m(Py.dict("Content-Type", "text/plain")), Py.str(value), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Rule corresponding to the given UID was not found or does not have a module with such Category and ID.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Rule corresponding to the given UID was not found or does not have a module with such Category and ID.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Gets the rule actions.
     *
     * @param ruleUID: The UID of the rule.
     *
     * @return A list of actions (JSON).
     */
    public Object getActions(String ruleUID) {
        Object response = null, status_code = null;
        try {
            response = this.client.get(("/rules/" + Py.str(ruleUID) + "/actions"), Py.m(Py.dict("Accept", "application/json")), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Rule corresponding to the given UID was not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Rule corresponding to the given UID was not found.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Gets the rule conditions.
     *
     * @param ruleUID: The UID of the rule.
     *
     * @return A list of conditions (JSON).
     */
    public Object getConditions(String ruleUID) {
        Object response = null, status_code = null;
        try {
            response = this.client.get(("/rules/" + Py.str(ruleUID) + "/conditions"), Py.m(Py.dict("Accept", "application/json")), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Rule corresponding to the given UID was not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Rule corresponding to the given UID was not found.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Gets the rule configuration values.
     *
     * @param ruleUID: The UID of the rule.
     *
     * @return The configuration of the rule (JSON).
     */
    public Object getConfiguration(String ruleUID) {
        Object response = null, status_code = null;
        try {
            response = this.client.get(("/rules/" + Py.str(ruleUID) + "/config"), Py.m(Py.dict("Accept", "application/json")), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Rule corresponding to the given UID was not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Rule corresponding to the given UID was not found.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Sets the rule configuration values.
     *
     * @param ruleUID: The UID of the rule.
     * @param configData: The new configuration data (as a dictionary).
     *
     * @return The updated configuration (JSON).
     */
    public Object updateConfiguration(String ruleUID, Map<String, Object> configData) {
        Object response = null, status_code = null;
        try {
            response = this.client.put(("/rules/" + Py.str(ruleUID) + "/config"), Py.m(Py.dict("Content-Type", "application/json")), Py.dumps(configData), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Rule corresponding to the given UID was not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Rule corresponding to the given UID was not found.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Sets the rule configuration values. Activates or deactivates the rule.
     *
     * @param ruleUID: The UID of the rule.
     * @param enable: If true, the rule will be activated. If false, the rule will be deactivated.
     *
     * @return The API response (status code).
     */
    public Object setRuleState(String ruleUID, Boolean enable) {
        Object response = null, status_code = null;
        try {
            response = this.client.post(("/rules/" + Py.str(ruleUID) + "/enable"), Py.m(Py.dict("Content-Type", "text/plain")), (Py.truthy(enable) ? (Object) "true" : (Object) "false"), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Rule corresponding to the given UID was not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Rule corresponding to the given UID was not found.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    public Object enable(String ruleUID) {
        return this.setRuleState(ruleUID, true);
    }

    public Object disable(String ruleUID) {
        return this.setRuleState(ruleUID, false);
    }

    /**
     * Executes the rule's actions immediately.
     *
     * @param ruleUID: The UID of the rule.
     * @param contextData: Optional context data for executing the rule.
     *
     * @return The API response (status code).
     */
    public Object runNow(String ruleUID, Map<String, Object> contextData) {
        Object response = null, status_code = null;
        try {
            response = this.client.post(("/rules/" + Py.str(ruleUID) + "/runnow"), Py.m(Py.dict("Content-Type", "application/json", "Accept", "application/json")), Py.dumps(Py.or(contextData, Py.dict())), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Rule corresponding to the given UID was not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Rule corresponding to the given UID was not found.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #runNow(String, Map)} with default values for the remaining parameters. */
    public Object runNow(String ruleUID) {
        return runNow(ruleUID, null);
    }

    /**
     * Gets the rule triggers.
     *
     * @param ruleUID: The UID of the rule.
     *
     * @return A list of triggers (JSON).
     */
    public Object getTriggers(String ruleUID) {
        Object response = null, status_code = null;
        try {
            response = this.client.get(("/rules/" + Py.str(ruleUID) + "/triggers"), Py.m(Py.dict("Accept", "application/json")), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Rule corresponding to the given UID was not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Rule corresponding to the given UID was not found.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Simulates the executions of rules filtered by tag 'Schedule' within the given times.
     *
     * @param fromTime: Simulates the executions of rules filtered by tag 'Schedule' within the given times.
     * @param untilTime: Simulates the executions of rules filtered by tag 'Schedule' within the given times.
     *
     * @return The simulation results (JSON).
     */
    public Object simulateSchedule(String fromTime, String untilTime) {
        Object response = null, status_code = null;
        try {
            response = this.client.get("/rules/schedule/simulations", Py.m(Py.dict("Accept", "application/json")), Py.m(Py.dict("from", fromTime, "until", untilTime)));
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 400)) {
                return Py.dict("error", "The max. simulation duration of 180 days is exceeded.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 400)) {
            return Py.dict("error", "The max. simulation duration of 180 days is exceeded.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }
}
