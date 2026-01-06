package kz.madi.assessment.repository;

import kz.madi.assessment.model.Message;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface MessageRepository extends CrudRepository<Message, UUID> {

    @Query("""
        SELECT id, user_id, chat_id, message_chat_n, version, payload
        FROM message
        WHERE chat_id = :chatId
        ORDER BY message_chat_n
        LIMIT :limit OFFSET :offset
    """)
    List<Message> findByChatIdPaged(@Param("chatId") UUID chatId,
                                    @Param("limit") long limit,
                                    @Param("offset") long offset);

    @Query("""
        SELECT id, user_id, chat_id, message_chat_n, version, payload
        FROM message
        WHERE user_id = :userId
        ORDER BY chat_id ASC, message_chat_n
        LIMIT :limit OFFSET :offset
    """)
    List<Message> findByUserIdPaged(@Param("userId") UUID userId,
                                    @Param("limit") long limit,
                                    @Param("offset") long offset);



    @Query("SELECT COALESCE(MAX(message_chat_n), 0) FROM message WHERE chat_id = :chatId")
    Long findMaxMessageChatN(@Param("chatId") UUID chatId);

}
