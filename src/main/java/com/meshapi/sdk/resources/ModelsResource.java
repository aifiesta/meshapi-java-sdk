package com.meshapi.sdk.resources;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.meshapi.sdk.\u0069nternal.HttpClient;
import com.meshapi.sdk.types.models.ModelInfo;
import com.meshapi.sdk.types.models.ModelParameters;
import com.meshapi.sdk.types.models.ModelSearchParams;
import com.meshapi.sdk.types.models.ModelsPage;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class ModelsResource {

    private static final TypeReference<List<ModelInfo>> MODEL_LIST = new TypeReference<>() {};
    private static final ObjectMapper MAPPER = new ObjectMapper();

    private final HttpClient http;

    public ModelsResource(HttpClient http) {
        this.http = http;
    }

    /** Returns all available models. Pass {@code Boolean.TRUE}/{@code Boolean.FALSE} to filter by free tier. */
    public List<ModelInfo> list(Boolean free) {
        return list(free, null, null);
    }

    /**
     * Returns models filtered by free tier, type, and/or provider.
     *
     * @param free     {@code true} for free models, {@code false} for paid; {@code null} for all
     * @param type     model type filter: {@code text}, {@code embedding}, {@code image}, {@code audio}, {@code video};
     *                 or {@code null} for all
     * @param provider provider name filter (e.g. {@code "openai"}); or {@code null} for all
     */
    public List<ModelInfo> list(Boolean free, String type, String provider) {
        StringBuilder qs = new StringBuilder();
        if (free != null) append(qs, "free", free.toString().toLowerCase());
        if (type != null) append(qs, "type", encode(type));
        if (provider != null) append(qs, "provider", encode(provider));
        Object[] arr = http.get("/v1/models", qs.length() > 0 ? qs.toString() : null, Object[].class);
        return MAPPER.convertValue(arr, MODEL_LIST);
    }

    /**
     * Returns only free-tier models.
     *
     * <p>Convenience wrapper over {@link #list(Boolean)} with {@code true}. The backend's
     * {@code /v1/models/free} shortcut was removed in favour of the {@code ?free=} query
     * parameter; this method stays so callers don't have to change.
     */
    public List<ModelInfo> free() {
        return list(Boolean.TRUE);
    }

    /**
     * Returns only paid-tier models.
     *
     * <p>Convenience wrapper over {@link #list(Boolean)} with {@code false} — see {@link #free()}.
     */
    public List<ModelInfo> paid() {
        return list(Boolean.FALSE);
    }

    /**
     * Search models (GET /v1/models/search).
     *
     * <p>Supports the query parameters q, free, discounted, input_modality, output_modality,
     * brand, sort, order, limit, offset. To filter by supported request parameters, use
     * {@link #search(ModelSearchParams, List)}.
     *
     * @param params search parameters (all optional)
     * @return a page of matching models
     */
    public ModelsPage search(ModelSearchParams params) {
        return search(params, null);
    }

    /**
     * Search models (GET /v1/models/search), restricted to models that support every given
     * request parameter.
     *
     * <p>Each entry in {@code parameters} is sent as a repeated {@code parameter} query value.
     * A model matches only when its {@code supported_parameters} holds <em>every</em> name
     * (AND semantics, unlike the other list filters). Names are case-insensitive; an unknown
     * name matches no models rather than failing the request. The page's
     * {@code facets.parameter} counts, per name, how many models remain if that name is added.
     *
     * @param params     search parameters (all optional; may be {@code null})
     * @param parameters request parameter names (e.g. {@code "seed"}, {@code "tools"}); or
     *                   {@code null} for no parameter filter
     * @return a page of matching models
     */
    public ModelsPage search(ModelSearchParams params, List<String> parameters) {
        String qs = searchQuery(params, parameters);
        return http.get("/v1/models/search", qs, ModelsPage.class);
    }

    /**
     * Get a single model by ID (GET /v1/models/{model_id}).
     *
     * <p>The backend route is {@code /v1/models/{model_id:path}}, so slashes in
     * provider-prefixed IDs like {@code "openai/gpt-4o"} are kept literal.
     * Other reserved characters are percent-encoded.
     *
     * @param modelId the model ID (e.g. {@code "openai/gpt-4o-mini"})
     * @return the model info
     */
    public ModelInfo get(String modelId) {
        return http.get("/v1/models/" + encodeModelId(modelId), ModelInfo.class);
    }

    /**
     * List every request parameter of a model (GET /v1/models/{model_id}/parameters).
     *
     * <p>Each entry describes the parameter, its value schema, the default Mesh assumes per
     * endpoint when the request omits it, its spelling on each endpoint, and which providers
     * support it. {@code support} is {@code all}, {@code some}, {@code none}, or
     * {@code unknown} when no provider of the model has a verdict for it. The names with
     * {@code support: all} equal the model's {@code supported_parameters}.
     *
     * @param modelId the model ID (e.g. {@code "openai/gpt-4o-mini"})
     * @return the model's parameter reference
     */
    public ModelParameters parameters(String modelId) {
        return http.get(parametersPath(modelId), ModelParameters.class);
    }

    // -----------------------------------------------------------------------
    // Helpers
    // -----------------------------------------------------------------------

    /** Builds the query string for a models search; returns {@code null} when empty. */
    static String searchQuery(ModelSearchParams params, List<String> parameters) {
        StringBuilder qs = new StringBuilder();
        if (params != null) {
            if (params.q != null) append(qs, "q", encode(params.q));
            if (params.free != null) append(qs, "free", params.free.toString().toLowerCase());
            if (params.discounted != null) append(qs, "discounted", params.discounted.toString().toLowerCase());
            if (params.inputModality != null) {
                for (String v : params.inputModality) append(qs, "input_modality", encode(v));
            }
            if (params.outputModality != null) {
                for (String v : params.outputModality) append(qs, "output_modality", encode(v));
            }
            if (params.brand != null) {
                for (String v : params.brand) append(qs, "brand", encode(v));
            }
            if (params.sort != null) append(qs, "sort", encode(params.sort));
            if (params.order != null) append(qs, "order", encode(params.order));
            if (params.limit != null) append(qs, "limit", String.valueOf(params.limit));
            if (params.offset != null) append(qs, "offset", String.valueOf(params.offset));
        }
        if (parameters != null) {
            for (String v : parameters) {
                if (v != null) append(qs, "parameter", encode(v));
            }
        }
        return qs.length() > 0 ? qs.toString() : null;
    }

    /** Path for the parameters endpoint of a model. */
    static String parametersPath(String modelId) {
        return "/v1/models/" + encodeModelId(modelId) + "/parameters";
    }

    /** Keeps "/" literal (path-style ID like "openai/gpt-4o"); encodes everything else. */
    private static String encodeModelId(String modelId) {
        return URLEncoder.encode(modelId, StandardCharsets.UTF_8)
                .replace("+", "%20")
                .replace("%2F", "/");
    }

    private static void append(StringBuilder sb, String key, String value) {
        if (sb.length() > 0) sb.append("&");
        sb.append(key).append("=").append(value);
    }

    private static String encode(String value) {
        return URLEncoder.encode(value, StandardCharsets.UTF_8).replace("+", "%20");
    }
}
