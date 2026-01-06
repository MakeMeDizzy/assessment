package kz.madi.assessment.dto;

import java.util.UUID;

public record EditMessageRequest(
        UUID id,
        Long version,
        String payload
) {
    public EditMessageRequest {
        if (id == null) {
            throw new IllegalArgumentException("id must not be null");
        }
        if (version == null) {
            throw new IllegalArgumentException("version must not be null");
        }
        if (payload == null || payload.isBlank()) {
            throw new IllegalArgumentException("payload must not be blank");
        }
    }
}

