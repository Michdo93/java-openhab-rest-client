package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Asynchronous variant of {@link Addons}: every method runs in the background and
 * returns a {@link CompletableFuture} (the counterpart of the Async classes in the Python library).
 */
public class AsyncAddons {

    private final Addons sync;
    private final OpenHABClient client;

    public AsyncAddons(OpenHABClient client) {
        this.client = client;
        this.sync = new Addons(client);
    }

    /** See {@link Addons#getAddons}. */
    public CompletableFuture<Object> getAddons(String serviceID, String language) {
        return CompletableFuture.supplyAsync(() -> sync.getAddons(serviceID, language), Background.EXECUTOR);
    }

    /** See {@link Addons#getAddons}. */
    public CompletableFuture<Object> getAddons() {
        return CompletableFuture.supplyAsync(() -> sync.getAddons(), Background.EXECUTOR);
    }

    /** See {@link Addons#getAddons}. */
    public CompletableFuture<Object> getAddons(String serviceID) {
        return CompletableFuture.supplyAsync(() -> sync.getAddons(serviceID), Background.EXECUTOR);
    }

    /** See {@link Addons#getAddons}. */
    public CompletableFuture<Object> getAddons(Map<String, ?> options) {
        return CompletableFuture.supplyAsync(() -> sync.getAddons(options), Background.EXECUTOR);
    }

    /** See {@link Addons#getAddon}. */
    public CompletableFuture<Object> getAddon(String addonID, String serviceID, String language) {
        return CompletableFuture.supplyAsync(() -> sync.getAddon(addonID, serviceID, language), Background.EXECUTOR);
    }

    /** See {@link Addons#getAddon}. */
    public CompletableFuture<Object> getAddon(String addonID) {
        return CompletableFuture.supplyAsync(() -> sync.getAddon(addonID), Background.EXECUTOR);
    }

    /** See {@link Addons#getAddon}. */
    public CompletableFuture<Object> getAddon(String addonID, String serviceID) {
        return CompletableFuture.supplyAsync(() -> sync.getAddon(addonID, serviceID), Background.EXECUTOR);
    }

    /** See {@link Addons#getAddon}. */
    public CompletableFuture<Object> getAddon(String addonID, Map<String, ?> options) {
        return CompletableFuture.supplyAsync(() -> sync.getAddon(addonID, options), Background.EXECUTOR);
    }

    /** See {@link Addons#getAddonConfig}. */
    public CompletableFuture<Object> getAddonConfig(String addonID, String serviceID) {
        return CompletableFuture.supplyAsync(() -> sync.getAddonConfig(addonID, serviceID), Background.EXECUTOR);
    }

    /** See {@link Addons#getAddonConfig}. */
    public CompletableFuture<Object> getAddonConfig(String addonID) {
        return CompletableFuture.supplyAsync(() -> sync.getAddonConfig(addonID), Background.EXECUTOR);
    }

    /** See {@link Addons#updateAddonConfig}. */
    public CompletableFuture<Object> updateAddonConfig(String addonID, Map<String, Object> configData, String serviceID) {
        return CompletableFuture.supplyAsync(() -> sync.updateAddonConfig(addonID, configData, serviceID), Background.EXECUTOR);
    }

    /** See {@link Addons#updateAddonConfig}. */
    public CompletableFuture<Object> updateAddonConfig(String addonID, Map<String, Object> configData) {
        return CompletableFuture.supplyAsync(() -> sync.updateAddonConfig(addonID, configData), Background.EXECUTOR);
    }

    /** See {@link Addons#installAddon}. */
    public CompletableFuture<Object> installAddon(String addonID, String serviceID) {
        return CompletableFuture.supplyAsync(() -> sync.installAddon(addonID, serviceID), Background.EXECUTOR);
    }

    /** See {@link Addons#installAddon}. */
    public CompletableFuture<Object> installAddon(String addonID) {
        return CompletableFuture.supplyAsync(() -> sync.installAddon(addonID), Background.EXECUTOR);
    }

    /** See {@link Addons#uninstallAddon}. */
    public CompletableFuture<Object> uninstallAddon(String addonID, String serviceID) {
        return CompletableFuture.supplyAsync(() -> sync.uninstallAddon(addonID, serviceID), Background.EXECUTOR);
    }

    /** See {@link Addons#uninstallAddon}. */
    public CompletableFuture<Object> uninstallAddon(String addonID) {
        return CompletableFuture.supplyAsync(() -> sync.uninstallAddon(addonID), Background.EXECUTOR);
    }

    /** See {@link Addons#getAddonServices}. */
    public CompletableFuture<Object> getAddonServices(String language) {
        return CompletableFuture.supplyAsync(() -> sync.getAddonServices(language), Background.EXECUTOR);
    }

    /** See {@link Addons#getAddonServices}. */
    public CompletableFuture<Object> getAddonServices() {
        return CompletableFuture.supplyAsync(() -> sync.getAddonServices(), Background.EXECUTOR);
    }

    /** See {@link Addons#getAddonSuggestions}. */
    public CompletableFuture<Object> getAddonSuggestions(String language) {
        return CompletableFuture.supplyAsync(() -> sync.getAddonSuggestions(language), Background.EXECUTOR);
    }

    /** See {@link Addons#getAddonSuggestions}. */
    public CompletableFuture<Object> getAddonSuggestions() {
        return CompletableFuture.supplyAsync(() -> sync.getAddonSuggestions(), Background.EXECUTOR);
    }

    /** See {@link Addons#getAddonTypes}. */
    public CompletableFuture<Object> getAddonTypes(String serviceID, String language) {
        return CompletableFuture.supplyAsync(() -> sync.getAddonTypes(serviceID, language), Background.EXECUTOR);
    }

    /** See {@link Addons#getAddonTypes}. */
    public CompletableFuture<Object> getAddonTypes() {
        return CompletableFuture.supplyAsync(() -> sync.getAddonTypes(), Background.EXECUTOR);
    }

    /** See {@link Addons#getAddonTypes}. */
    public CompletableFuture<Object> getAddonTypes(String serviceID) {
        return CompletableFuture.supplyAsync(() -> sync.getAddonTypes(serviceID), Background.EXECUTOR);
    }

    /** See {@link Addons#getAddonTypes}. */
    public CompletableFuture<Object> getAddonTypes(Map<String, ?> options) {
        return CompletableFuture.supplyAsync(() -> sync.getAddonTypes(options), Background.EXECUTOR);
    }

    /** See {@link Addons#installAddonFromUrl}. */
    public CompletableFuture<Object> installAddonFromUrl(String url) {
        return CompletableFuture.supplyAsync(() -> sync.installAddonFromUrl(url), Background.EXECUTOR);
    }
}
