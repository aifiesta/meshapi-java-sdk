package com.meshapi.sdk.types.conversations;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.meshapi.sdk.types.memories.MemoryBindingRequest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ConversationRequestSerializationTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void fieldsAreTopLevelProperties() throws Exception {
        ConversationRequest request = ConversationRequest.builder()
                .put("a", "x")
                .put("b", 2)
                .build();
        assertEquals("{\"a\":\"x\",\"b\":2}", mapper.writeValueAsString(request));
    }

    @Test
    void nullValueRemovesField() throws Exception {
        ConversationRequest request = ConversationRequest.builder()
                .put("a", "x")
                .put("a", null)
                .build();
        assertEquals("{}", mapper.writeValueAsString(request));
    }

    @Test
    void memoryBindingRequestSerialises() throws Exception {
        MemoryBindingRequest request = MemoryBindingRequest.builder().put("k", true).build();
        assertEquals("{\"k\":true}", mapper.writeValueAsString(request));
    }
}
