package com.meshapi.sdk.resources;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/** Builds request paths with safely encoded path segments. */
final class Paths {

    private Paths() {
    }

    /**
     * Encodes one path segment.
     *
     * @param name  parameter name, used in the error message
     * @param value segment value
     * @return the encoded segment
     * @throws IllegalArgumentException if the value is null or blank
     */
    static String segment(String name, String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(name + " must not be null or blank");
        }
        return URLEncoder.encode(value, StandardCharsets.UTF_8).replace("+", "%20");
    }
}
