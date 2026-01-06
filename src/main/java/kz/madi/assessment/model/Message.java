package kz.madi.assessment.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import org.springframework.data.relational.core.mapping.Table;

import java.util.UUID;

@Table(value = "message")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Message {

    @Id
    private UUID id;
    private UUID userId;
    private UUID chatId;

    private Long messageChatN;

    @Version
    private Long version;

    private String payload;
}
