package com.meshapi.sdk.types.websearch;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.List;

/**
 * Response body for {@code POST /v1/web/search}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class WebSearchResponse {

    /** Search results as returned by the API. */
    @JsonProperty("results")
    public List<JsonNode> results;

    /**
     * Images found for the query. {@code null} when images were not requested,
     * empty when none were found.
     */
    @JsonProperty("images")
    public List<WebSearchImage> images;
}
