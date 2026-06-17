package io.github.michdo93.openhab;

import static io.github.michdo93.openhab.OpenHABClient.headers;
import static io.github.michdo93.openhab.OpenHABClient.params;

/** openHAB Auth REST API – /rest/auth */
public class Auth {

    private final OpenHABClient client;

    public Auth(OpenHABClient client) { this.client = client; }

    // ── API Tokens ────────────────────────────────────────────────────────────

    /** GET /rest/auth/apitokens */
    public Object getAPITokens() throws OpenHABException {
        return client.get("/auth/apitokens", headers("Accept", "application/json"), null);
    }

    /**
     * POST /rest/auth/apitokens
     * Create a new API token.
     *
     * @param tokenName  name for the new token
     * @param scope      optional scope string (may be null)
     */
    public Object createAPIToken(String tokenName, String scope) throws OpenHABException {
        return client.post("/auth/apitokens",
                headers("Accept", "application/json"),
                null,
                params("tokenName", tokenName, "scope", scope));
    }

    /** DELETE /rest/auth/apitokens/{tokenName} */
    public Object deleteAPIToken(String tokenName) throws OpenHABException {
        return client.delete("/auth/apitokens/" + tokenName);
    }

    // ── Sessions ──────────────────────────────────────────────────────────────

    /** GET /rest/auth/sessions */
    public Object getSessions() throws OpenHABException {
        return client.get("/auth/sessions", headers("Accept", "application/json"), null);
    }

    /**
     * DELETE /rest/auth/sessions/{sessionId}
     * Revoke / log out a session.
     */
    public Object deleteSession(String sessionId) throws OpenHABException {
        return client.delete("/auth/sessions/" + sessionId);
    }

    // ── Token exchange (OAuth2 password grant) ─────────────────────────────────

    /**
     * POST /rest/auth/token
     * Exchange credentials for an access token (OAuth2 password grant).
     *
     * @param grantType    typically {@code password} or {@code refresh_token}
     * @param username     openHAB username
     * @param password     openHAB password
     * @param refreshToken existing refresh token (for refresh_token grant)
     * @param clientId     OAuth client id
     * @param redirectUri  OAuth redirect URI
     */
    public Object getToken(String grantType, String username, String password,
                            String refreshToken, String clientId,
                            String redirectUri) throws OpenHABException {
        return client.post("/auth/token",
                headers("Content-Type", "application/x-www-form-urlencoded",
                        "Accept", "application/json"),
                buildForm("grant_type", grantType,
                          "username",    username,
                          "password",    password,
                          "refresh_token", refreshToken,
                          "client_id",   clientId,
                          "redirect_uri", redirectUri),
                null);
    }

    /** DELETE /rest/auth/logout */
    public Object logout(String refreshToken, String id) throws OpenHABException {
        return client.delete("/auth/logout", null, null,
                params("refresh_token", refreshToken, "id", id));
    }

    // ── helper ────────────────────────────────────────────────────────────────

    private static String buildForm(String... kv) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i + 1 < kv.length; i += 2) {
            if (kv[i + 1] == null) continue;
            if (sb.length() > 0) sb.append('&');
            sb.append(encode(kv[i])).append('=').append(encode(kv[i + 1]));
        }
        return sb.toString();
    }

    private static String encode(String v) {
        try {
            return java.net.URLEncoder.encode(v, java.nio.charset.StandardCharsets.UTF_8.name());
        } catch (java.io.UnsupportedEncodingException e) {
            return v;
        }
    }
}
