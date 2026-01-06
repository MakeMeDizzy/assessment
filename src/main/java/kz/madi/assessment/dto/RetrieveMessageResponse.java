package kz.madi.assessment.dto;

import java.util.List;

public record RetrieveMessageResponse(
        long page,
        long size,
        List<MessageResponse> items
) {
}
