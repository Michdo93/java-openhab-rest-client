package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;

/**
 * <p>Generated from Transformations.py of python-openhab-rest-client (tools/py2java.py).
 */
@SuppressWarnings({"unused", "unchecked"})
public class Transformations {

    private final OpenHABClient client;

    /**
     * Initializes the Transformations class with an OpenHABClient object.
     *
     * @param client an instance of OpenHABClient that is used for REST-API communication
     */
    public Transformations(OpenHABClient client) {
        this.client = client;
    }

    /**
     * Get a list of all transformations.
     *
     * @return A list of transformations (JSON).
     */
    public Object getTransformations() {
        Object response = null, status_code = null;
        try {
            response = this.client.get("/transformations", Py.m(Py.dict("Accept", "application/json")), null);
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

    /**
     * Get a single transformation.
     *
     * @param transformationUID: The transformationUID of the transformation to retrieve.
     *
     * @return The transformation (JSON).
     */
    public Object getTransformation(String transformationUID) {
        Object response = null, status_code = null;
        try {
            response = this.client.get(("/transformations/" + Py.str(transformationUID)), Py.m(Py.dict("Accept", "application/json")), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 404)) {
                return Py.dict("error", "Not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "Not found.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Update a single transformation.
     *
     * @param transformationUID: The transformationUID of the transformation to update.
     * @param transformationData: The new data for the transformation.
     *
     * @return The response to the transformation update request (JSON).
     */
    public Object updateTransformation(String transformationUID, Object transformationData) {
        Object response = null, status_code = null;
        try {
            response = this.client.put(("/transformations/" + Py.str(transformationUID)), Py.m(Py.dict("Content-Type", "application/json")), Py.dumps(transformationData), null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 400)) {
                return Py.dict("error", "Bad Request (content missing or invalid)");
            } else if (Py.eq(status_code, 405)) {
                return Py.dict("error", "Transformation not editable.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 400)) {
            return Py.dict("error", "Bad Request (content missing or invalid)");
        } else if (Py.eq(status_code, 405)) {
            return Py.dict("error", "Transformation not editable.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Delete a single transformation.
     *
     * @param transformationUID: The transformationUID of the transformation to delete.
     *
     * @return The response to the transformation update request (JSON) or status/error message.
     */
    public Object deleteTransformation(String transformationUID) {
        Object response = null, status_code = null;
        try {
            response = this.client.delete(("/transformations/" + Py.str(transformationUID)), null, null, null);
            if (Py.isStatus(response)) {
                status_code = Py.get(response, "status");
            } else {
                return response;
            }
        } catch (OpenHABHTTPError err) {
            status_code = err.status;
            if (Py.eq(status_code, 405)) {
                return Py.dict("error", "Transformation not editable.");
            } else if (Py.eq(status_code, 404)) {
                return Py.dict("error", "UID not found.");
            } else {
                return Py.dict("error", ("HTTP error " + Py.str(status_code) + ": " + Py.str(Py.str(err))));
            }
        } catch (OpenHABRequestException err) {
            return Py.dict("error", ("Request error: " + Py.str(Py.str(err))));
        }
        if (Py.eq(status_code, 200)) {
            return Py.dict("message", "OK");
        } else if (Py.eq(status_code, 404)) {
            return Py.dict("error", "UID not found.");
        } else if (Py.eq(status_code, 405)) {
            return Py.dict("error", "Transformation not editable.");
        }
        return Py.dict("error", ("Unexpected response: " + Py.str(status_code)));
    }

    /**
     * Get all transformation services.
     *
     * @return A list of transformation services (JSON).
     */
    public Object getTransformationServices() {
        Object response = null, status_code = null;
        try {
            response = this.client.get("/transformations/services", Py.m(Py.dict("Accept", "application/json")), null);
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
}
