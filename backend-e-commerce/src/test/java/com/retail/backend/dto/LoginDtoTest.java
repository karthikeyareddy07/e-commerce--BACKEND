package com.retail.backend.dto;

import jakarta.validation.Validation;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.json.JsonMapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LoginDtoTest {
    @Test
    void loginRequiresValidEmailAndNonblankPassword() {
        try (var factory = Validation.buildDefaultValidatorFactory()) {
            var validator = factory.getValidator();
            var request = new LoginRequest();
            request.setEmail("invalid");
            request.setPassword(" ");
            assertEquals(2, validator.validate(request).size());
            request.setEmail("user@example.com");
            request.setPassword("sample-password");
            assertTrue(validator.validate(request).isEmpty());
        }
    }

    @Test
    void loginResponseSerializesMessageAndToken() {
        var json = new JsonMapper().valueToTree(new LoginResponse("Success", "sample-token"));
        assertEquals("Success", json.get("message").asString());
        assertEquals("sample-token", json.get("token").asString());
    }
}
