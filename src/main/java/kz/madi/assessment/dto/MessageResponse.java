package kz.madi.assessment.dto;

import java.util.UUID;

public record MessageResponse(
        UUID id,
        UUID userId,
        UUID chatId,
        Long messageChatN,
        Long version,
        String payload
) {
}
