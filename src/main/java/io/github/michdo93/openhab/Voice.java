package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;

/**
 * <p>Generated from Voice.py of python-openhab-rest-client (tools/py2java.py).
 */
@SuppressWarnings({"unused", "unchecked"})
public class Voice {

    private final OpenHABClient client;

    /**
     * Initializes the Voice class with an OpenHABClient object.
     *
     * @param client an instance of OpenHABClient that is used for REST-API communication
     */
    public Voice(OpenHABClient client) {
        this.client = client;
    }

    /**
     * Gets the default voice.
     *
     * @return A dictionary with the details of the default voice.
     */
    public Object getDefaultVoice(String language) {
        Object response = null, status_code = null;
        try {
            response = this.client.get("/voice/defaultvoice", Py.m(Py.dict("Accept", "application/json", "Accept-Language", language)), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "No default voice was found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "No default voice was found.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #getDefaultVoice(String)} with default values for the remaining parameters. */
    public Object getDefaultVoice() {
        return getDefaultVoice(null);
    }

    /**
     * Start dialog processing for a given audio source.
     *
     * @param sourceID: The ID of the audio source.
     * @param ksID: The ID of the keyword spotter (optional).
     * @param sttID: The ID of the speech-to-text system (optional).
     * @param ttsID: The ID of the text-to-speech system (optional).
     * @param voiceID: The ID of the voice (optional).
     * @param hliIDs: A comma-separated list of interpreter IDs (optional).
     * @param sinkID: The ID of the audio output (optional).
     * @param keyword: The keyword used to start the dialog (optional).
     * @param listeningItem: The name of the item to listen to (optional).
     * @param language: The language for the request (optional).
     *
     * @return The response from the server.
     */
    public Object startDialog(String sourceID, String ksID, String sttID, String ttsID, String voiceID, String hliIDs, String sinkID, String keyword, String listeningItem, String language) {
        Object response = null, status_code = null;
        try {
            response = this.client.post("/voice/dialog/start", Py.m((Py.truthy(language) ? (Object) Py.dict("Accept-Language", language) : (Object) Py.dict())), null, Py.m(Py.dict("sourceId", sourceID, "ksId", ksID, "sttId", sttID, "ttsId", ttsID, "voiceId", voiceID, "hliIds", hliIDs, "sinkId", sinkID, "keyword", keyword, "listeningItem", listeningItem)));
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 400)) {
                return Py.dict("error", "Services are missing or language is not supported by services or dialog processing is already started for the audio source.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 400)) {
            return Py.dict("error", "Services are missing or language is not supported by services or dialog processing is already started for the audio source.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #startDialog(String, String, String, String, String, String, String, String, String, String)} with default values for the remaining parameters. */
    public Object startDialog(String sourceID) {
        return startDialog(sourceID, null, null, null, null, null, null, null, null, null);
    }

    /** Like {@link #startDialog(String, String, String, String, String, String, String, String, String, String)} with default values for the remaining parameters. */
    public Object startDialog(String sourceID, String ksID) {
        return startDialog(sourceID, ksID, null, null, null, null, null, null, null, null);
    }

    /** Like {@link #startDialog(String, String, String, String, String, String, String, String, String, String)} with default values for the remaining parameters. */
    public Object startDialog(String sourceID, String ksID, String sttID) {
        return startDialog(sourceID, ksID, sttID, null, null, null, null, null, null, null);
    }

    /** Like {@link #startDialog(String, String, String, String, String, String, String, String, String, String)} with default values for the remaining parameters. */
    public Object startDialog(String sourceID, String ksID, String sttID, String ttsID) {
        return startDialog(sourceID, ksID, sttID, ttsID, null, null, null, null, null, null);
    }

    /** Like {@link #startDialog(String, String, String, String, String, String, String, String, String, String)} with default values for the remaining parameters. */
    public Object startDialog(String sourceID, String ksID, String sttID, String ttsID, String voiceID) {
        return startDialog(sourceID, ksID, sttID, ttsID, voiceID, null, null, null, null, null);
    }

    /** Like {@link #startDialog(String, String, String, String, String, String, String, String, String, String)} with default values for the remaining parameters. */
    public Object startDialog(String sourceID, String ksID, String sttID, String ttsID, String voiceID, String hliIDs) {
        return startDialog(sourceID, ksID, sttID, ttsID, voiceID, hliIDs, null, null, null, null);
    }

    /** Like {@link #startDialog(String, String, String, String, String, String, String, String, String, String)} with default values for the remaining parameters. */
    public Object startDialog(String sourceID, String ksID, String sttID, String ttsID, String voiceID, String hliIDs, String sinkID) {
        return startDialog(sourceID, ksID, sttID, ttsID, voiceID, hliIDs, sinkID, null, null, null);
    }

    /** Like {@link #startDialog(String, String, String, String, String, String, String, String, String, String)} with default values for the remaining parameters. */
    public Object startDialog(String sourceID, String ksID, String sttID, String ttsID, String voiceID, String hliIDs, String sinkID, String keyword) {
        return startDialog(sourceID, ksID, sttID, ttsID, voiceID, hliIDs, sinkID, keyword, null, null);
    }

    /** Like {@link #startDialog(String, String, String, String, String, String, String, String, String, String)} with default values for the remaining parameters. */
    public Object startDialog(String sourceID, String ksID, String sttID, String ttsID, String voiceID, String hliIDs, String sinkID, String keyword, String listeningItem) {
        return startDialog(sourceID, ksID, sttID, ttsID, voiceID, hliIDs, sinkID, keyword, listeningItem, null);
    }

    /**
     * Like {@link #startDialog(String, String, String, String, String, String, String, String, String, String)}, the optional parameters given by name,
     * e.g. {@code Map.of("ksID", …)}. Allowed: ksID, sttID, ttsID, voiceID, hliIDs, sinkID, keyword, listeningItem, language.
     */
    public Object startDialog(String sourceID, Map<String, ?> options) {
        Py.checkOptions(options, "startDialog", "ksID", "sttID", "ttsID", "voiceID", "hliIDs", "sinkID", "keyword", "listeningItem", "language");
        return startDialog(sourceID, Py.opt(options, "ksID", String.class), Py.opt(options, "sttID", String.class), Py.opt(options, "ttsID", String.class), Py.opt(options, "voiceID", String.class), Py.opt(options, "hliIDs", String.class), Py.opt(options, "sinkID", String.class), Py.opt(options, "keyword", String.class), Py.opt(options, "listeningItem", String.class), Py.opt(options, "language", String.class));
    }

    /**
     * Stop dialog processing for a given audio source.
     *
     * @param sourceID: The ID of the audio source.
     * @return The response from the server.
     */
    public Object stopDialog(String sourceID) {
        Object response = null, status_code = null;
        try {
            response = this.client.post("/voice/dialog/stop", null, null, Py.m(Py.dict("sourceId", sourceID)));
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 405)) {
                return Py.dict("error", "No dialog processing is started for the audio source.");
            } else if (Py.eq(status_code, 404)) {
                return Py.dict("error", "No audio source was found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "No audio source was found.");
        } else if (Py.eq(status_code, 400)) {
            return Py.dict("error", "No dialog processing is started for the audio source.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Get the list of all interpreters.
     *
     * @param language: The language for the request (optional).
     *
     * @return A list of interpreters if successful.
     */
    public Object getInterpreters(String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.get("/voice/interpreters", Py.m(headers), null);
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

    /** Like {@link #getInterpreters(String)} with default values for the remaining parameters. */
    public Object getInterpreters() {
        return getInterpreters(null);
    }

    /**
     * Sends a text to the default human language interpreter.
     *
     * @param text: The text to be interpreted.
     * @param language: The language of the text.
     * @param IDs: A list of interpreter IDs (optional).
     *
     * @return The response from the server.
     */
    public Object interpretText(String text, String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Content-Type", "text/plain", "Accept", "text/plain");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.post("/voice/interpreters", Py.m(headers), text, null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 400)) {
                return Py.dict("error", ("Interpretation exception occurs: " + Py.str(Py.str(err))));
            } else if (Py.eq(status_code, 404)) {
                return Py.dict("error", "No human language interpreter was found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "No human language interpreter was found.");
        } else if (Py.eq(status_code, 400)) {
            return Py.dict("error", "Interpretation exception occurs.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #interpretText(String, String)} with default values for the remaining parameters. */
    public Object interpretText(String text) {
        return interpretText(text, null);
    }

    /**
     * Gets a single interpreter.
     *
     * @param interpreterID: The ID of the interpreter.
     * @param language: The language for the request (optional).
     *
     * @return The details of the interpreter.
     */
    public Object getInterpreter(String interpreterID, String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.get(("/voice/interpreters/" + Py.str(interpreterID)), Py.m(headers), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Interpreter not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Interpreter not found.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #getInterpreter(String, String)} with default values for the remaining parameters. */
    public Object getInterpreter(String interpreterID) {
        return getInterpreter(interpreterID, null);
    }

    /**
     * Sends a text to a given human language interpreter(s).
     *
     * @param text: The text to be interpreted.
     * @param language: The language of the text.
     * @param IDs: A list of interpreter IDs.
     *
     * @return The response from the server.
     */
    public Object interpretTextBatch(String text, List<?> IDs, String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Content-Type", "text/plain", "Accept", "text/plain");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.post(("/voice/interpreters/" + Py.str(Py.join(",", IDs))), Py.m(headers), text, null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 400)) {
                return Py.dict("error", ("Interpretation exception occurs: " + Py.str(Py.str(err))));
            } else if (Py.eq(status_code, 404)) {
                return Py.dict("error", "No human language interpreter was found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "No human language interpreter was found.");
        } else if (Py.eq(status_code, 400)) {
            return Py.dict("error", "Interpretation exception occurs.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #interpretTextBatch(String, List, String)} with default values for the remaining parameters. */
    public Object interpretTextBatch(String text, List<?> IDs) {
        return interpretTextBatch(text, IDs, null);
    }

    /**
     * Executes a simple dialog sequence without keyword spotting for a given audio source.
     *
     * @param sourceID: The ID of the audio source.
     * @param sttID: The ID of the speech-to-text system.
     * @param ttsID: The ID of the text-to-speech system.
     * @param voiceID: The ID of the voice.
     * @param hliIDs: A list of interpreter IDs (optional).
     * @param sinkID: The ID of the audio output (optional).
     * @param listeningItem: The name of the item to listen to (optional).
     * @param language: The language for the request (optional).
     *
     * @return The response from the server.
     */
    public Object listenAndAnswer(String sourceID, String sttID, String ttsID, String voiceID, List<?> hliIDs, String sinkID, String listeningItem, String language) {
        Object response = null, status_code = null;
        try {
            response = this.client.post("/voice/listenandanswer", Py.m((Py.truthy(language) ? (Object) Py.dict("Accept-Language", language) : (Object) Py.dict())), null, Py.m(Py.dict("sourceId", sourceID, "sttId", sttID, "ttsId", ttsID, "voiceId", voiceID, "hliIds", (Py.truthy(hliIDs) ? (Object) Py.join(",", hliIDs) : (Object) null), "sinkId", sinkID, "listeningItem", listeningItem)));
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 400)) {
                return Py.dict("error", "Services are missing or language is not supported by services or dialog processing is already started for the audio source.");
            } else if (Py.eq(status_code, 404)) {
                return Py.dict("error", "One of the given ids is wrong.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "One of the given ids is wrong.");
        } else if (Py.eq(status_code, 400)) {
            return Py.dict("error", "Services are missing or language is not supported by services or dialog processing is already started for the audio source.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #listenAndAnswer(String, String, String, String, List, String, String, String)} with default values for the remaining parameters. */
    public Object listenAndAnswer(String sourceID, String sttID, String ttsID, String voiceID, List<?> hliIDs, String sinkID, String listeningItem) {
        return listenAndAnswer(sourceID, sttID, ttsID, voiceID, hliIDs, sinkID, listeningItem, null);
    }

    /**
     * Speaks a given text with a given voice through the given audio sink.
     *
     * @param text: The text to be spoken.
     * @param voiceID: The ID of the voice.
     * @param sinkID: The ID of the audio output.
     * @param volume: The volume level (default: 100).
     *
     * @return The response from the server.
     */
    public Object sayText(String text, String voiceID, String sinkID, String volume) {
        if (volume == null) {
            volume = "100";
        }
        Object response = null, status_code = null;
        try {
            response = this.client.post("/voice/say", Py.m(Py.dict("Content-Type", "text/plain")), text, Py.m(Py.dict("voiceid", voiceID, "sinkid", sinkID, "volume", volume)));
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

    /** Like {@link #sayText(String, String, String, String)} with default values for the remaining parameters. */
    public Object sayText(String text, String voiceID, String sinkID) {
        return sayText(text, voiceID, sinkID, null);
    }

    /**
     * Get the list of all voices.
     *
     * @return A list of voices if successful.
     */
    public Object getVoices(String language) {
        Object response = null, status_code = null;
        try {
            response = this.client.get("/voice/voices", Py.m(Py.dict("Accept", "application/json", "Accept-Language", language)), null);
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

    /** Like {@link #getVoices(String)} with default values for the remaining parameters. */
    public Object getVoices() {
        return getVoices(null);
    }
}
