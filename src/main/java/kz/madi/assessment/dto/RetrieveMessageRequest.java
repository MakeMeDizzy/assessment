package kz.madi.assessment.dto;

import java.util.UUID;

public record RetrieveMessageRequest(
        UUID chatId,
        UUID userId,
        Long page,
        Long size
) {
    public RetrieveMessageRequest {
        if (chatId == null && userId == null) {
            throw new IllegalArgumentException("chatId or userId must be provided");
        }
        long p = (page == null) ? 0 : page;
        long s = (size == null) ? 20 : size;

        if (p < 0) throw new IllegalArgumentException("page must be >= 0");
        if (s <= 0 || s > 200) throw new IllegalArgumentException("size must be in range 1..200");

        page = p;
        size = s;
    }
}
