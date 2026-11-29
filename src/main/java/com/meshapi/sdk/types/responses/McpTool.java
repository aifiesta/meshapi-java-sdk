package com.meshapi.sdk.types.responses;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * An MCP tool entry for the {@code tools} array of a {@code POST /v1/responses} request.
 *
 * <p>Names a registered MCP server by its label. Serialised with {@code type: "mcp"}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public final class McpTool {

    @JsonProperty("type")
    private final String type = "mcp";

    @JsonProperty("server_label")
    private final String serverLabel;

    @JsonProperty("require_approval")
    private final String requireApproval;

    private McpTool(Builder b) {
        this.serverLabel = b.serverLabel;
        this.requireApproval = b.requireApproval;
    }

    /** @return a new builder. */
    public static Builder builder() {
        return new Builder();
    }

    /** @return always {@code "mcp"}. */
    public String getType() {
        return type;
    }

    /** @return the label of the registered MCP server. */
    public String getServerLabel() {
        return serverLabel;
    }

    /** @return the approval mode. */
    public String getRequireApproval() {
        return requireApproval;
    }

    /** Builder for {@link McpTool}. */
    public static final class Builder {
        private String serverLabel;
        private String requireApproval = "never";

        private Builder() {
        }

        /** Sets the label of the registered MCP server. Required. */
        public Builder serverLabel(String serverLabel) {
            this.serverLabel = serverLabel;
            return this;
        }

        /** Sets the approval mode. Defaults to {@code "never"}. */
        public Builder requireApproval(String requireApproval) {
            this.requireApproval = requireApproval;
            return this;
        }

        /** @return the built tool. */
        public McpTool build() {
            if (serverLabel == null || serverLabel.isEmpty()) {
                throw new IllegalStateException("serverLabel is required");
            }
            return new McpTool(this);
        }
    }
}
