package kz.madi.assessment.dto;


import java.util.UUID;

public record CreateMessageRequest(
        UUID userId,
        UUID chatId,
        String payload
) {
    public CreateMessageRequest {
        if (userId == null) {
            throw new IllegalArgumentException("userId must not be null");
        }
        if (chatId == null) {
            throw new IllegalArgumentException("chatId must not be null");
        }
        if (payload == null || payload.isBlank()) {
            throw new IllegalArgumentException("payload must not be blank");
        }
    }
}
