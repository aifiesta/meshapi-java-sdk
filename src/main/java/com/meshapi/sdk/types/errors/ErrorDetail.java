package com.meshapi.sdk.types.errors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Error body returned by the MeshAPI gateway inside the {@code error} envelope.
 *
 * <p>When a request is refused because of a single parameter, {@link #param} names it,
 * {@link #paramReason} explains why it was refused and, for parameters that accept a
 * closed set of values, {@link #acceptedValues} lists the values the gateway accepts.
 * All three fields are optional and may be {@code null}.
 *
 * <pre>{@code
 * try {
 *     client.video().generate(request);
 * } catch (MeshAPIError e) {
 *     ErrorDetail detail = e.getErrorDetail();
 *     if (detail != null && detail.acceptedValues != null) {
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

    /** Error type. */
    @JsonProperty("type")
    public String type;

    /** Machine-readable error code. */
    @JsonProperty("code")
    public String code;

    /** Name of the request parameter that caused the error, if any. */
    @JsonProperty("param")
    public String param;

    /** Why {@link #param} was refused, if the gateway reports a reason. */
    @JsonProperty("param_reason")
    public String paramReason;

    /**
     * Values accepted for {@link #param} when it takes a closed set of values.
     * Elements may be strings, numbers or booleans depending on the parameter.
     * {@code null} when the parameter has no closed set (for example a range).
     */
    @JsonProperty("accepted_values")
    public List<Object> acceptedValues;

    /** Creates an empty error detail. */
    public ErrorDetail() {
    }

    @Override
    public String toString() {
        return "ErrorDetail{"
                + "message='" + message + '\''
                + ", type='" + type + '\''
                + ", code='" + code + '\''
                + ", param='" + param + '\''
                + ", paramReason='" + paramReason + '\''
                + ", acceptedValues=" + acceptedValues
                + '}';
    }
}
