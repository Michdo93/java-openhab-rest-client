package io.github.michdo93.openhab;

import java.util.Map;
import static io.github.michdo93.openhab.OpenHABClient.headers;
import static io.github.michdo93.openhab.OpenHABClient.params;

/** openHAB Voice REST API – /rest/voice */
public class Voice {

    private final OpenHABClient client;

    public Voice(OpenHABClient client) { this.client = client; }

    // ── Voices ────────────────────────────────────────────────────────────────

    /** GET /rest/voice/voices */
    public Object getVoices() throws OpenHABException {
        return client.get("/voice/voices", headers("Accept", "application/json"), null);
    }

    /** GET /rest/voice/defaultvoice */
    public Object getDefaultVoice() throws OpenHABException {
        return client.get("/voice/defaultvoice", headers("Accept", "application/json"), null);
    }

    // ── Text-to-Speech ────────────────────────────────────────────────────────

    /**
     * POST /rest/voice/say
     * Speak text through the given audio sink.
     *
     * @param text      text to speak
     * @param voiceId   TTS voice id (may be null → default)
     * @param sinkId    audio sink id (may be null → default)
     * @param volume    volume 0–100 (may be null)
     */
    public Object say(String text, String voiceId,
                       String sinkId, Integer volume) throws OpenHABException {
        return client.post("/voice/say",
                headers("Content-Type", "text/plain"),
                text,
                params("voiceid", voiceId,
                       "sinkid",  sinkId,
                       "volume",  volume != null ? String.valueOf(volume) : null));
    }

    /** Convenience – speak with defaults. */
    public Object say(String text) throws OpenHABException {
        return say(text, null, null, null);
    }

    // ── Interpreters ──────────────────────────────────────────────────────────

    /** GET /rest/voice/interpreters */
    public Object getInterpreters() throws OpenHABException {
        return getInterpreters(null);
    }

    public Object getInterpreters(String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/voice/interpreters", h, null);
    }

    /** GET /rest/voice/interpreters/{hliId} */
    public Object getInterpreter(String hliId) throws OpenHABException {
        return getInterpreter(hliId, null);
    }

    public Object getInterpreter(String hliId, String language) throws OpenHABException {
        Map<String, String> h = headers("Accept", "application/json");
        if (language != null) h.put("Accept-Language", language);
        return client.get("/voice/interpreters/" + hliId, h, null);
    }

    /**
     * POST /rest/voice/interpreters
     * Send a text to all available HLIs and return the first non-null result.
     */
    public Object interpret(String text) throws OpenHABException {
        return interpret(text, null, null);
    }

    public Object interpret(String text, String hliIds, String language) throws OpenHABException {
        Map<String, String> h = headers("Content-Type", "text/plain", "Accept", "text/plain");
        if (language != null) h.put("Accept-Language", language);
        return client.post("/voice/interpreters",
                h, text, params("ids", hliIds));
    }

    /**
     * POST /rest/voice/interpreters/{hliId}
     * Send a text to a specific HLI.
     */
    public Object interpret(String hliId, String text, String language,
                             boolean accept) throws OpenHABException {
        Map<String, String> h = headers("Content-Type", "text/plain", "Accept", "text/plain");
        if (language != null) h.put("Accept-Language", language);
        return client.post("/voice/interpreters/" + hliId, h, text, null);
    }

    // ── Dialog ────────────────────────────────────────────────────────────────

    /** GET /rest/voice/dialogs */
    public Object getDialogs() throws OpenHABException {
        return client.get("/voice/dialogs", headers("Accept", "application/json"), null);
    }

    /**
     * POST /rest/voice/dialogs/start
     * Start a dialog processing loop.
     */
    public Object startDialog(String sourceId, String ksId, String sttId,
                               String ttsId, String voiceId, String hliIds,
                               String sinkId, String keyword,
                               String listeningItem) throws OpenHABException {
        return client.post("/voice/dialogs/start", null, null,
                params("sourceId",      sourceId,
                       "ksId",          ksId,
                       "sttId",         sttId,
                       "ttsId",         ttsId,
                       "voiceId",       voiceId,
                       "hliIds",        hliIds,
                       "sinkId",        sinkId,
                       "keyword",       keyword,
                       "listeningItem", listeningItem));
    }

    /** POST /rest/voice/dialogs/stop */
    public Object stopDialog(String sourceId) throws OpenHABException {
        return client.post("/voice/dialogs/stop", null, null, params("sourceId", sourceId));
    }

    /**
     * POST /rest/voice/listenandanswer
     * Trigger a single listening session.
     */
    public Object listenAndAnswer(String sourceId, String sttId, String ttsId,
                                   String voiceId, String hliIds,
                                   String sinkId, String listeningItem) throws OpenHABException {
        return client.post("/voice/listenandanswer", null, null,
                params("sourceId",      sourceId,
                       "sttId",         sttId,
                       "ttsId",         ttsId,
                       "voiceId",       voiceId,
                       "hliIds",        hliIds,
                       "sinkId",        sinkId,
                       "listeningItem", listeningItem));
    }
}
