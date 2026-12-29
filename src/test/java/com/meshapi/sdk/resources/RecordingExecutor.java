package com.meshapi.sdk.resources;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;

/** Records the last request and returns an empty JSON object. */
final class RecordingExecutor implements RequestExecutor {
    String method;
    String path;
    Object body;

    @Override
    public JsonNode execute(String method, String path, Object body) {
        this.method = method;
        this.path = path;
        this.body = body;
        return JsonNodeFactory.instance.objectNode();
    }
}
