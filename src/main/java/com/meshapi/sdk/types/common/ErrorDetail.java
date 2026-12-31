package com.meshapi.sdk.types.common;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Collections;
import java.util.List;

/**
 * The {@code error} object returned in a MeshAPI error response body.
 *
 * <p>On a validation refusal (for example a 422), {@link #param} names the rejected
 * request parameter, {@link #paramReason} gives a short machine-readable reason, and,
 * when the parameter only accepts a closed set of values, {@link #acceptedValues}
 * lists them. All of these fields are optional and may be {@code null}.</p>
 *
 * <pre>{@code
 * try {
 *     client.videos().generate(request);
 * } catch (MeshAPIError e) {
 *     ErrorDetail detail = e.getDetail();
 *     if (detail != null && detail.hasAcceptedValues()) {
 *         System.out.println(detail.param + " accepts " + detail.acceptedValues);
 *     }
 * }
 * }</pre>
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ErrorDetail {

    /** Human-readable error message. */
    @JsonProperty("message")
    public String message;

    /** Error type, for example {@code invalid_request_error}. */
    @JsonProperty("type")
    public String type;

    /** Machine-readable error code. */
    @JsonProperty("code")
    public String code;

    /** Name of the request parameter that caused the error, if any. */
    @JsonProperty("param")
    public String param;

    /**
     * Short machine-readable reason why {@link #param} was rejected, if the server
     * provides one.
     */
    @JsonProperty("param_reason")
    public String paramReason;

    /**
     * Values accepted for {@link #param} when it only allows a closed set.
     * Elements keep their JSON type (string, number or boolean). {@code null} when
     * the server does not list accepted values.
     */
    @JsonProperty("accepted_values")
    public List<Object> acceptedValues;

    public ErrorDetail() {
    }

    /**
     * @return {@code true} if the server listed at least one accepted value.
     */
    public boolean hasAcceptedValues() {
        return acceptedValues != null && !acceptedValues.isEmpty();
    }

    /**
     * @return the accepted values, or an empty unmodifiable list if none were sent.
     */
    public List<Object> getAcceptedValues() {
        return acceptedValues == null
                ? Collections.emptyList()
                : Collections.unmodifiableList(acceptedValues);
    }

    /**
     * @return the reason {@link #param} was rejected, or {@code null}.
     */
    public String getParamReason() {
        return paramReason;
    }

    @Override
    public String toString() {
        return "ErrorDetail{message='" + message + "', type='" + type + "', code='" + code
                + "', param='" + param + "', paramReason='" + paramReason
                + "', acceptedValues=" + acceptedValues + "}";
    }
}
