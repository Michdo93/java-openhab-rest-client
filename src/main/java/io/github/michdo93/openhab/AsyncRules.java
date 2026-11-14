package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Asynchronous variant of {@link Rules}: every method runs in the background and
 * returns a {@link CompletableFuture} (the counterpart of the Async classes in the Python library).
 */
public class AsyncRules {

    private final Rules sync;
    private final OpenHABClient client;

    public AsyncRules(OpenHABClient client) {
        this.client = client;
        this.sync = new Rules(client);
    }

    /** See {@link Rules#getRules}. */
    public CompletableFuture<Object> getRules(String prefix, Object tags, Boolean summary, Boolean staticDataOnly) {
        return CompletableFuture.supplyAsync(() -> sync.getRules(prefix, tags, summary, staticDataOnly), Background.EXECUTOR);
    }

    /** See {@link Rules#getRules}. */
    public CompletableFuture<Object> getRules() {
        return CompletableFuture.supplyAsync(() -> sync.getRules(), Background.EXECUTOR);
    }

    /** See {@link Rules#getRules}. */
    public CompletableFuture<Object> getRules(String prefix) {
        return CompletableFuture.supplyAsync(() -> sync.getRules(prefix), Background.EXECUTOR);
    }

    /** See {@link Rules#getRules}. */
    public CompletableFuture<Object> getRules(String prefix, Object tags) {
        return CompletableFuture.supplyAsync(() -> sync.getRules(prefix, tags), Background.EXECUTOR);
    }

    /** See {@link Rules#getRules}. */
    public CompletableFuture<Object> getRules(String prefix, Object tags, Boolean summary) {
        return CompletableFuture.supplyAsync(() -> sync.getRules(prefix, tags, summary), Background.EXECUTOR);
    }

    /** See {@link Rules#getRules}. */
    public CompletableFuture<Object> getRules(Map<String, ?> options) {
        return CompletableFuture.supplyAsync(() -> sync.getRules(options), Background.EXECUTOR);
    }

    /** See {@link Rules#createRule}. */
    public CompletableFuture<Object> createRule(Map<String, Object> ruleData) {
        return CompletableFuture.supplyAsync(() -> sync.createRule(ruleData), Background.EXECUTOR);
    }

    /** See {@link Rules#getRule}. */
    public CompletableFuture<Object> getRule(String ruleUID) {
        return CompletableFuture.supplyAsync(() -> sync.getRule(ruleUID), Background.EXECUTOR);
    }

    /** See {@link Rules#updateRule}. */
    public CompletableFuture<Object> updateRule(String ruleUID, Map<String, Object> ruleData) {
        return CompletableFuture.supplyAsync(() -> sync.updateRule(ruleUID, ruleData), Background.EXECUTOR);
    }

    /** See {@link Rules#deleteRule}. */
    public CompletableFuture<Object> deleteRule(String ruleUID) {
        return CompletableFuture.supplyAsync(() -> sync.deleteRule(ruleUID), Background.EXECUTOR);
    }

    /** See {@link Rules#getModule}. */
    public CompletableFuture<Object> getModule(String ruleUID, String moduleCategory, String moduleID) {
        return CompletableFuture.supplyAsync(() -> sync.getModule(ruleUID, moduleCategory, moduleID), Background.EXECUTOR);
    }

    /** See {@link Rules#getModuleConfig}. */
    public CompletableFuture<Object> getModuleConfig(String ruleUID, String moduleCategory, String moduleID) {
        return CompletableFuture.supplyAsync(() -> sync.getModuleConfig(ruleUID, moduleCategory, moduleID), Background.EXECUTOR);
    }

    /** See {@link Rules#getModuleConfigParam}. */
    public CompletableFuture<Object> getModuleConfigParam(String ruleUID, String moduleCategory, String moduleID, String param) {
        return CompletableFuture.supplyAsync(() -> sync.getModuleConfigParam(ruleUID, moduleCategory, moduleID, param), Background.EXECUTOR);
    }

    /** See {@link Rules#setModuleConfigParam}. */
    public CompletableFuture<Object> setModuleConfigParam(String ruleUID, String moduleCategory, String moduleID, String param, String value) {
        return CompletableFuture.supplyAsync(() -> sync.setModuleConfigParam(ruleUID, moduleCategory, moduleID, param, value), Background.EXECUTOR);
    }

    /** See {@link Rules#getActions}. */
    public CompletableFuture<Object> getActions(String ruleUID) {
        return CompletableFuture.supplyAsync(() -> sync.getActions(ruleUID), Background.EXECUTOR);
    }

    /** See {@link Rules#getConditions}. */
    public CompletableFuture<Object> getConditions(String ruleUID) {
        return CompletableFuture.supplyAsync(() -> sync.getConditions(ruleUID), Background.EXECUTOR);
    }

    /** See {@link Rules#getConfiguration}. */
    public CompletableFuture<Object> getConfiguration(String ruleUID) {
        return CompletableFuture.supplyAsync(() -> sync.getConfiguration(ruleUID), Background.EXECUTOR);
    }

    /** See {@link Rules#updateConfiguration}. */
    public CompletableFuture<Object> updateConfiguration(String ruleUID, Map<String, Object> configData) {
        return CompletableFuture.supplyAsync(() -> sync.updateConfiguration(ruleUID, configData), Background.EXECUTOR);
    }

    /** See {@link Rules#setRuleState}. */
    public CompletableFuture<Object> setRuleState(String ruleUID, Boolean enable) {
        return CompletableFuture.supplyAsync(() -> sync.setRuleState(ruleUID, enable), Background.EXECUTOR);
    }

    /** See {@link Rules#enable}. */
    public CompletableFuture<Object> enable(String ruleUID) {
        return CompletableFuture.supplyAsync(() -> sync.enable(ruleUID), Background.EXECUTOR);
    }

    /** See {@link Rules#disable}. */
    public CompletableFuture<Object> disable(String ruleUID) {
        return CompletableFuture.supplyAsync(() -> sync.disable(ruleUID), Background.EXECUTOR);
    }

    /** See {@link Rules#runNow}. */
    public CompletableFuture<Object> runNow(String ruleUID, Map<String, Object> contextData) {
        return CompletableFuture.supplyAsync(() -> sync.runNow(ruleUID, contextData), Background.EXECUTOR);
    }

    /** See {@link Rules#runNow}. */
    public CompletableFuture<Object> runNow(String ruleUID) {
        return CompletableFuture.supplyAsync(() -> sync.runNow(ruleUID), Background.EXECUTOR);
    }

    /** See {@link Rules#getTriggers}. */
    public CompletableFuture<Object> getTriggers(String ruleUID) {
        return CompletableFuture.supplyAsync(() -> sync.getTriggers(ruleUID), Background.EXECUTOR);
    }

    /** See {@link Rules#simulateSchedule}. */
    public CompletableFuture<Object> simulateSchedule(String fromTime, String untilTime) {
        return CompletableFuture.supplyAsync(() -> sync.simulateSchedule(fromTime, untilTime), Background.EXECUTOR);
    }
}
