package kz.madi.assessment.service.impl;

import kz.madi.assessment.exception.NotFoundException;
import kz.madi.assessment.exception.VersionConflictException;
import kz.madi.assessment.model.Message;
import kz.madi.assessment.repository.MessageRepository;
import kz.madi.assessment.service.MessageService;
import lombok.AllArgsConstructor;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

@Service
@AllArgsConstructor
public class MessageServiceImpl implements MessageService {

    private final MessageRepository messageRepository;
    private static final int MAX_RETRIES = 20;

    @Override
    @Transactional
    public Message create(UUID userId, UUID chatId, String payload) {
        for (int attempt = 1; attempt <= MAX_RETRIES; attempt++) {
            try {
                Long maxN = messageRepository.findMaxMessageChatN(chatId);
                Long nextN = maxN + 1;

                Message message = Message.builder()
                        .id(UUID.randomUUID())
                        .userId(userId)
                        .chatId(chatId)
                        .messageChatN(nextN)
                        .payload(payload)
                        .build();

                return messageRepository.save(message);

            } catch (DuplicateKeyException e) {
                if (attempt == MAX_RETRIES) {
                    throw new RuntimeException(
                            "Failed to create message after " + MAX_RETRIES + " attempts", e
                    );
                }
                backoffWithJitter(attempt);
            }
        }

        throw new IllegalStateException("Unreachable code");
    }

    @Override
    @Transactional
    public Message edit(UUID messageId, Long expectedVersion, String payload) {
        Message msg = messageRepository.findById(messageId)
                .orElseThrow(() -> new NotFoundException("Message not found: " + messageId));

        if (!msg.getVersion().equals(expectedVersion)){
            throw new VersionConflictException(messageId, expectedVersion, msg.getVersion());
        }

        msg.setPayload(payload);

        try {
            return messageRepository.save(msg);
        } catch (OptimisticLockingFailureException e){
            throw new VersionConflictException(messageId, expectedVersion, null);
        }

    }

    @Override
    @Transactional(readOnly = true)
    public List<Message> retrieve(UUID chatId, UUID userId, long page, long size) {
        long offset = page * size;

        if (chatId != null) {
            return messageRepository.findByChatIdPaged(chatId, size, offset);
        }
        return messageRepository.findByUserIdPaged(userId, size, offset);
    }

    private void backoffWithJitter(int attempt) {
        int jitterMs = ThreadLocalRandom.current().nextInt(5, 31);
        long sleepMs = jitterMs + (attempt * 2L);

        try {
            Thread.sleep(sleepMs);
        } catch (InterruptedException ie) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Interrupted while retrying message creation", ie);
        }
    }

}
