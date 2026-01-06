package kz.madi.assessment.service;

import kz.madi.assessment.model.Message;

import java.util.List;
import java.util.UUID;

public interface MessageService {
    Message create(UUID userId, UUID chatId, String payload);
    Message edit(UUID messageId, Long expectedVersion, String payload);
    List<Message> retrieve(UUID chatId, UUID userId, long page, long size);

}
