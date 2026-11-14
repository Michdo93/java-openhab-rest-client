package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;

/**
 * <p>Generated from Auth.py of python-openhab-rest-client (tools/py2java.py).
 */
@SuppressWarnings({"unused", "unchecked"})
public class Auth {

    private final OpenHABClient client;

    /**
     * Initializes the Auth class with an OpenHABClient object.
     *
     * @param client an instance of OpenHABClient that is used for REST-API communication
     */
    public Auth(OpenHABClient client) {
        this.client = client;
    }

    /**
     * Retrieve the API tokens associated with the authenticated user.
     *
     * @param language: (Optional) Language setting for the API request.
     *
     * @return JSON response from the server.
     */
    public Object getAPITokens() {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Accept", "application/json");
        try {
            response = this.client.get("/auth/apitokens", Py.m(headers), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 401)) {
                return Py.dict("error", "User is not authenticated.");
            } else if (Py.eq(status_code, 404)) {
                return Py.dict("error", "User not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "User not found.");
        } else if (Py.eq(status_code, 401)) {
            return Py.dict("error", "User is not authenticated.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Revoke a specific API token associated with the authenticated user.
     *
     * @param tokenName: Name of the API token to be revoked.
     * @param language: (Optional) Language setting for the API request.
     *
     * @return JSON response from the server.
     */
    public Object revokeAPIToken(String tokenName) {
        Object response = null, status_code = null;
        try {
            response = this.client.delete(("/auth/apitokens/" + Py.str(tokenName)), null, null, null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 401)) {
                return Py.dict("error", "User is not authenticated.");
            } else if (Py.eq(status_code, 404)) {
                return Py.dict("error", "User not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "User not found.");
        } else if (Py.eq(status_code, 401)) {
            return Py.dict("error", "User is not authenticated.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Terminate the session associated with a refresh token.
     *
     * @param refreshToken: The refresh token used to delete the session.
     * @param id: The user ID associated with the refresh token.
     *
     * @return JSON response from the server.
     */
    public Object logout(String refreshToken, String sessionID) {
        Object data = null, headers = null, response = null, status_code = null;
        headers = Py.dict("Content-Type", "application/x-www-form-urlencoded");
        data = Py.dict("refresh_token", refreshToken, "id", sessionID);
        try {
            response = this.client.post("/auth/logout", Py.m(headers), data, null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 401)) {
                return Py.dict("error", "User is not authenticated.");
            } else if (Py.eq(status_code, 404)) {
                return Py.dict("error", "User not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "User not found.");
        } else if (Py.eq(status_code, 401)) {
            return Py.dict("error", "User is not authenticated.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Retrieve the sessions associated with the authenticated user.
     *
     * @return JSON response from the server.
     */
    public Object getSessions() {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Accept", "application/json");
        try {
            response = this.client.get("/auth/sessions", Py.m(headers), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 401)) {
                return Py.dict("error", "User is not authenticated.");
            } else if (Py.eq(status_code, 404)) {
                return Py.dict("error", "User not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "User not found.");
        } else if (Py.eq(status_code, 401)) {
            return Py.dict("error", "User is not authenticated.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Obtain access and refresh tokens.
     *
     * @param useCookie: (Optional) Whether to use cookies for the session.
     * @param grantType: (Optional) The type of grant being requested.
     * @param code: (Optional) Authorization code for authentication.
     * @param redirectUri: (Optional) Redirect URI for OAuth authentication.
     * @param clientID: (Optional) Client ID for authentication.
     * @param refreshToken: (Optional) Refresh token for token renewal.
     * @param codeVerifier: (Optional) Code verifier for PKCE authentication.
     *
     * @return JSON response from the server.
     */
    public Object getToken(Boolean useCookie, String grantType, String code, String redirectURI, String clientID, String refreshToken, String codeVerifier) {
        if (useCookie == null) {
            useCookie = false;
        }
        Object body = null, encodedBody = null, headers = null, params = null, response = null, status_code = null;
        headers = Py.dict("Content-Type", "application/x-www-form-urlencoded", "Accept", "application/json");
        params = Py.dict("useCookie", Py.lower(Py.str(useCookie)));
        body = Py.dict("grant_type", grantType, "code", code, "redirect_uri", redirectURI, "client_id", clientID, "refresh_token", refreshToken, "code_verifier", codeVerifier);
        body = Py.withoutNone(body);
        encodedBody = Py.urlencode(body);
        try {
            response = this.client.post("/auth/token", Py.m(headers), encodedBody, Py.m(params));
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 400)) {
                return Py.dict("error", "Invalid request parameters.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return response;
        } else if (Py.eq(status_code, 400)) {
            return Py.dict("error", "Invalid request parameters.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #getToken(Boolean, String, String, String, String, String, String)} with default values for the remaining parameters. */
    public Object getToken() {
        return getToken(null, null, null, null, null, null, null);
    }

    /** Like {@link #getToken(Boolean, String, String, String, String, String, String)} with default values for the remaining parameters. */
    public Object getToken(Boolean useCookie) {
        return getToken(useCookie, null, null, null, null, null, null);
    }

    /** Like {@link #getToken(Boolean, String, String, String, String, String, String)} with default values for the remaining parameters. */
    public Object getToken(Boolean useCookie, String grantType) {
        return getToken(useCookie, grantType, null, null, null, null, null);
    }

    /** Like {@link #getToken(Boolean, String, String, String, String, String, String)} with default values for the remaining parameters. */
    public Object getToken(Boolean useCookie, String grantType, String code) {
        return getToken(useCookie, grantType, code, null, null, null, null);
    }

    /** Like {@link #getToken(Boolean, String, String, String, String, String, String)} with default values for the remaining parameters. */
    public Object getToken(Boolean useCookie, String grantType, String code, String redirectURI) {
        return getToken(useCookie, grantType, code, redirectURI, null, null, null);
    }

    /** Like {@link #getToken(Boolean, String, String, String, String, String, String)} with default values for the remaining parameters. */
    public Object getToken(Boolean useCookie, String grantType, String code, String redirectURI, String clientID) {
        return getToken(useCookie, grantType, code, redirectURI, clientID, null, null);
    }

    /** Like {@link #getToken(Boolean, String, String, String, String, String, String)} with default values for the remaining parameters. */
    public Object getToken(Boolean useCookie, String grantType, String code, String redirectURI, String clientID, String refreshToken) {
        return getToken(useCookie, grantType, code, redirectURI, clientID, refreshToken, null);
    }

    /**
     * Like {@link #getToken(Boolean, String, String, String, String, String, String)}, the optional parameters given by name,
     * e.g. {@code Map.of("useCookie", …)}. Allowed: useCookie, grantType, code, redirectURI, clientID, refreshToken, codeVerifier.
     */
    public Object getToken(Map<String, ?> options) {
        Py.checkOptions(options, "getToken", "useCookie", "grantType", "code", "redirectURI", "clientID", "refreshToken", "codeVerifier");
        return getToken(Py.opt(options, "useCookie", Boolean.class), Py.opt(options, "grantType", String.class), Py.opt(options, "code", String.class), Py.opt(options, "redirectURI", String.class), Py.opt(options, "clientID", String.class), Py.opt(options, "refreshToken", String.class), Py.opt(options, "codeVerifier", String.class));
    }
}
