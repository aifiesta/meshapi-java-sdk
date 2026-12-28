package com.meshapi.sdk.resources;

import java.util.Map;

/**
 * Minimal transport used by the conversation and memory binding resources.
 *
 * <p>The client wires this to its HTTP layer, which handles authentication, retries and error
 * mapping. Tests can supply a fake implementation.
 */
public interface ApiTransport {

    /**
     * Sends a GET request.
     *
     * @param path  request path, already encoded
     * @param query query parameters, may be {@code null}
     * @param type  response type
     * @param <T>   response type
     * @return the decoded response
     */
    <T> T get(String path, Map<String, String> query, Class<T> type);

    /**
     * Sends a POST request with a JSON body.
     *
     * @param path request path, already encoded
     * @param body request body, may be {@code null}
     * @param type response type
     * @param <T>  response type
     * @return the decoded response
     */
    <T> T post(String path, Object body, Class<T> type);

    /**
     * Sends a DELETE request.
     *
     * @param path request path, already encoded
     * @param type response type
     * @param <T>  response type
     * @return the decoded response
     */
    <T> T delete(String path, Class<T> type);
}
