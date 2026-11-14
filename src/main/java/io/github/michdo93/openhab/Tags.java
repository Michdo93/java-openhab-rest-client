package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;

/**
 * <p>Generated from Tags.py of python-openhab-rest-client (tools/py2java.py).
 */
@SuppressWarnings({"unused", "unchecked"})
public class Tags {

    private final OpenHABClient client;

    /**
     * Initializes the Tags class with an OpenHABClient object.
     *
     * @param client an instance of OpenHABClient that is used for REST-API communication
     */
    public Tags(OpenHABClient client) {
        this.client = client;
    }

    /**
     * Get all available semantic tags.
     *
     * @param language: Optional headers for language setting.
     *
     * @return A list of semantic tags (JSON).
     */
    public Object getTags(String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.get("/tags", Py.m(headers), null);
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

    /** Like {@link #getTags(String)} with default values for the remaining parameters. */
    public Object getTags() {
        return getTags(null);
    }

    /**
     * Creates a new semantic tag and adds it to the registry.
     *
     * @param tagData: The data object for the tag to be created.
     * @param language: Optional headers for language setting.
     *
     * @return The response to the tag creation request (JSON).
     */
    public Object createTag(Object tagData, String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Content-Type", "application/json", "Accept", "*/*");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.post("/tags", Py.m(headers), Py.dumps(tagData), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 400)) {
                return Py.dict("error", "The tag identifier is invalid or the tag label is missing.");
            } else if (Py.eq(status_code, 409)) {
                return Py.dict("error", "A tag with the same identifier already exists.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 201)) {
            return Py.dict("message", "Created");
        } else if (Py.eq(status_code, 400)) {
            return Py.dict("error", "The tag identifier is invalid or the tag label is missing.");
        } else if (Py.eq(status_code, 409)) {
            return Py.dict("error", "A tag with the same identifier already exists.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #createTag(Object, String)} with default values for the remaining parameters. */
    public Object createTag(Object tagData) {
        return createTag(tagData, null);
    }

    /**
     * Gets a semantic tag and its sub-tags.
     *
     * @param tagID: The ID of the tag to retrieve.
     * @param language: Optional headers for language setting.
     *
     * @return The tag object and its sub-tags (JSON).
     */
    public Object getTag(String tagID, String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Accept", "application/json");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.get(("/tags/" + Py.str(tagID)), Py.m(headers), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Semantic tag not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Semantic tag not found.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #getTag(String, String)} with default values for the remaining parameters. */
    public Object getTag(String tagID) {
        return getTag(tagID, null);
    }

    /**
     * Updates a semantic tag.
     *
     * @param tagID: The ID of the tag to be updated.
     * @param tagData: The new tag data.
     * @param language: Optional headers for language setting.
     *
     * @return The response to the tag update request (JSON).
     */
    public Object updateTag(String tagID, Object tagData, String language) {
        Object headers = null, response = null, status_code = null;
        headers = Py.dict("Content-Type", "application/json", "Accept", "*/*");
        if (Py.truthy(language)) {
            Py.set(headers, "Accept-Language", language);
        }
        try {
            response = this.client.put(("/tags/" + Py.str(tagID)), Py.m(headers), Py.dumps(tagData), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 405)) {
                return Py.dict("error", "Semantic tag not editable.");
            } else if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Semantic tag not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Semantic tag not found.");
        } else if (Py.eq(status_code, 405)) {
            return Py.dict("error", "Semantic tag not editable.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #updateTag(String, Object, String)} with default values for the remaining parameters. */
    public Object updateTag(String tagID, Object tagData) {
        return updateTag(tagID, tagData, null);
    }

    /**
     * Removes a semantic tag and its sub-tags from the registry.
     *
     * @param tagID: The ID of the tag to be removed.
     * @param language: Optional headers for language setting.
     *
     * @return The response to the tag deletion request (JSON).
     */
    public Object deleteTag(String tagID, String language) {
        Object response = null, status_code = null;
        try {
            response = this.client.delete(("/tags/" + Py.str(tagID)), Py.m((Py.truthy(language) ? (Object) Py.dict("Accept-Language", language) : (Object) Py.dict())), null, null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 405)) {
                return Py.dict("error", "Semantic tag not removable.");
            } else if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Semantic tag not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK, was deleted.");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Semantic tag not found.");
        } else if (Py.eq(status_code, 405)) {
            return Py.dict("error", "Semantic tag not removable.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /** Like {@link #deleteTag(String, String)} with default values for the remaining parameters. */
    public Object deleteTag(String tagID) {
        return deleteTag(tagID, null);
    }
}
