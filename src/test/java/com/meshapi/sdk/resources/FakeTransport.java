package com.meshapi.sdk.resources;

import java.util.Map;

final class FakeTransport implements ApiTransport {
    String method;
    String path;
    Object body;
    Map<String, String> query;

    @Override
    public <T> T get(String path, Map<String, String> query, Class<T> type) {
        this.method = "GET";
        this.path = path;
        this.query = query;
        return null;
    }

    @Override
    public <T> T post(String path, Object body, Class<T> type) {
        this.method = "POST";
        this.path = path;
        this.body = body;
        return null;
    }

    @Override
    public <T> T delete(String path, Class<T> type) {
        this.method = "DELETE";
        this.path = path;
        return null;
    }
}
