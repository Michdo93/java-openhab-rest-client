package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Asynchronous variant of {@link Voice}: every method runs in the background and
 * returns a {@link CompletableFuture} (the counterpart of the Async classes in the Python library).
 */
public class AsyncVoice {

    private final Voice sync;
    private final OpenHABClient client;

    public AsyncVoice(OpenHABClient client) {
        this.client = client;
        this.sync = new Voice(client);
    }

    /** See {@link Voice#getDefaultVoice}. */
    public CompletableFuture<Object> getDefaultVoice(String language) {
        return CompletableFuture.supplyAsync(() -> sync.getDefaultVoice(language), Background.EXECUTOR);
    }

    /** See {@link Voice#getDefaultVoice}. */
    public CompletableFuture<Object> getDefaultVoice() {
        return CompletableFuture.supplyAsync(() -> sync.getDefaultVoice(), Background.EXECUTOR);
    }

    /** See {@link Voice#startDialog}. */
    public CompletableFuture<Object> startDialog(String sourceID, String ksID, String sttID, String ttsID, String voiceID, String hliIDs, String sinkID, String keyword, String listeningItem, String language) {
        return CompletableFuture.supplyAsync(() -> sync.startDialog(sourceID, ksID, sttID, ttsID, voiceID, hliIDs, sinkID, keyword, listeningItem, language), Background.EXECUTOR);
    }

    /** See {@link Voice#startDialog}. */
    public CompletableFuture<Object> startDialog(String sourceID) {
        return CompletableFuture.supplyAsync(() -> sync.startDialog(sourceID), Background.EXECUTOR);
    }

    /** See {@link Voice#startDialog}. */
    public CompletableFuture<Object> startDialog(String sourceID, String ksID) {
        return CompletableFuture.supplyAsync(() -> sync.startDialog(sourceID, ksID), Background.EXECUTOR);
    }

    /** See {@link Voice#startDialog}. */
    public CompletableFuture<Object> startDialog(String sourceID, String ksID, String sttID) {
        return CompletableFuture.supplyAsync(() -> sync.startDialog(sourceID, ksID, sttID), Background.EXECUTOR);
    }

    /** See {@link Voice#startDialog}. */
    public CompletableFuture<Object> startDialog(String sourceID, String ksID, String sttID, String ttsID) {
        return CompletableFuture.supplyAsync(() -> sync.startDialog(sourceID, ksID, sttID, ttsID), Background.EXECUTOR);
    }

    /** See {@link Voice#startDialog}. */
    public CompletableFuture<Object> startDialog(String sourceID, String ksID, String sttID, String ttsID, String voiceID) {
        return CompletableFuture.supplyAsync(() -> sync.startDialog(sourceID, ksID, sttID, ttsID, voiceID), Background.EXECUTOR);
    }

    /** See {@link Voice#startDialog}. */
    public CompletableFuture<Object> startDialog(String sourceID, String ksID, String sttID, String ttsID, String voiceID, String hliIDs) {
        return CompletableFuture.supplyAsync(() -> sync.startDialog(sourceID, ksID, sttID, ttsID, voiceID, hliIDs), Background.EXECUTOR);
    }

    /** See {@link Voice#startDialog}. */
    public CompletableFuture<Object> startDialog(String sourceID, String ksID, String sttID, String ttsID, String voiceID, String hliIDs, String sinkID) {
        return CompletableFuture.supplyAsync(() -> sync.startDialog(sourceID, ksID, sttID, ttsID, voiceID, hliIDs, sinkID), Background.EXECUTOR);
    }

    /** See {@link Voice#startDialog}. */
    public CompletableFuture<Object> startDialog(String sourceID, String ksID, String sttID, String ttsID, String voiceID, String hliIDs, String sinkID, String keyword) {
        return CompletableFuture.supplyAsync(() -> sync.startDialog(sourceID, ksID, sttID, ttsID, voiceID, hliIDs, sinkID, keyword), Background.EXECUTOR);
    }

    /** See {@link Voice#startDialog}. */
    public CompletableFuture<Object> startDialog(String sourceID, String ksID, String sttID, String ttsID, String voiceID, String hliIDs, String sinkID, String keyword, String listeningItem) {
        return CompletableFuture.supplyAsync(() -> sync.startDialog(sourceID, ksID, sttID, ttsID, voiceID, hliIDs, sinkID, keyword, listeningItem), Background.EXECUTOR);
    }

    /** See {@link Voice#startDialog}. */
    public CompletableFuture<Object> startDialog(String sourceID, Map<String, ?> options) {
        return CompletableFuture.supplyAsync(() -> sync.startDialog(sourceID, options), Background.EXECUTOR);
    }

    /** See {@link Voice#stopDialog}. */
    public CompletableFuture<Object> stopDialog(String sourceID) {
        return CompletableFuture.supplyAsync(() -> sync.stopDialog(sourceID), Background.EXECUTOR);
    }

    /** See {@link Voice#getInterpreters}. */
    public CompletableFuture<Object> getInterpreters(String language) {
        return CompletableFuture.supplyAsync(() -> sync.getInterpreters(language), Background.EXECUTOR);
    }

    /** See {@link Voice#getInterpreters}. */
    public CompletableFuture<Object> getInterpreters() {
        return CompletableFuture.supplyAsync(() -> sync.getInterpreters(), Background.EXECUTOR);
    }

    /** See {@link Voice#interpretText}. */
    public CompletableFuture<Object> interpretText(String text, String language) {
        return CompletableFuture.supplyAsync(() -> sync.interpretText(text, language), Background.EXECUTOR);
    }

    /** See {@link Voice#interpretText}. */
    public CompletableFuture<Object> interpretText(String text) {
        return CompletableFuture.supplyAsync(() -> sync.interpretText(text), Background.EXECUTOR);
    }

    /** See {@link Voice#getInterpreter}. */
    public CompletableFuture<Object> getInterpreter(String interpreterID, String language) {
        return CompletableFuture.supplyAsync(() -> sync.getInterpreter(interpreterID, language), Background.EXECUTOR);
    }

    /** See {@link Voice#getInterpreter}. */
    public CompletableFuture<Object> getInterpreter(String interpreterID) {
        return CompletableFuture.supplyAsync(() -> sync.getInterpreter(interpreterID), Background.EXECUTOR);
    }

    /** See {@link Voice#interpretTextBatch}. */
    public CompletableFuture<Object> interpretTextBatch(String text, List<?> IDs, String language) {
        return CompletableFuture.supplyAsync(() -> sync.interpretTextBatch(text, IDs, language), Background.EXECUTOR);
    }

    /** See {@link Voice#interpretTextBatch}. */
    public CompletableFuture<Object> interpretTextBatch(String text, List<?> IDs) {
        return CompletableFuture.supplyAsync(() -> sync.interpretTextBatch(text, IDs), Background.EXECUTOR);
    }

    /** See {@link Voice#listenAndAnswer}. */
    public CompletableFuture<Object> listenAndAnswer(String sourceID, String sttID, String ttsID, String voiceID, List<?> hliIDs, String sinkID, String listeningItem, String language) {
        return CompletableFuture.supplyAsync(() -> sync.listenAndAnswer(sourceID, sttID, ttsID, voiceID, hliIDs, sinkID, listeningItem, language), Background.EXECUTOR);
    }

    /** See {@link Voice#listenAndAnswer}. */
    public CompletableFuture<Object> listenAndAnswer(String sourceID, String sttID, String ttsID, String voiceID, List<?> hliIDs, String sinkID, String listeningItem) {
        return CompletableFuture.supplyAsync(() -> sync.listenAndAnswer(sourceID, sttID, ttsID, voiceID, hliIDs, sinkID, listeningItem), Background.EXECUTOR);
    }

    /** See {@link Voice#sayText}. */
    public CompletableFuture<Object> sayText(String text, String voiceID, String sinkID, String volume) {
        return CompletableFuture.supplyAsync(() -> sync.sayText(text, voiceID, sinkID, volume), Background.EXECUTOR);
    }

    /** See {@link Voice#sayText}. */
    public CompletableFuture<Object> sayText(String text, String voiceID, String sinkID) {
        return CompletableFuture.supplyAsync(() -> sync.sayText(text, voiceID, sinkID), Background.EXECUTOR);
    }

    /** See {@link Voice#getVoices}. */
    public CompletableFuture<Object> getVoices(String language) {
        return CompletableFuture.supplyAsync(() -> sync.getVoices(language), Background.EXECUTOR);
    }

    /** See {@link Voice#getVoices}. */
    public CompletableFuture<Object> getVoices() {
        return CompletableFuture.supplyAsync(() -> sync.getVoices(), Background.EXECUTOR);
    }
}
