package kz.madi.assessment.controller;

import kz.madi.assessment.dto.*;
import kz.madi.assessment.model.Message;
import kz.madi.assessment.service.MessageService;
import lombok.AllArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
@AllArgsConstructor
public class MessageController {

    private final MessageService messageService;

    @MessageMapping("/chat/send")
    @SendTo("/topic/messages")
    public MessageResponse createMessage(CreateMessageRequest request){
        Message msg = messageService.create(request.userId(), request.chatId(), request.payload());
        return new MessageResponse(
                msg.getId(),
                msg.getUserId(),
                msg.getChatId(),
                msg.getMessageChatN(),
                msg.getVersion(),
                msg.getPayload()
                );
    }

    @MessageMapping("/chat/edit")
    @SendTo("/topic/messages")
    public MessageResponse editMessage(EditMessageRequest request) {
        Message msg = messageService.edit(request.id(), request.version(), request.payload());
        return new MessageResponse(
                msg.getId(),
                msg.getUserId(),
                msg.getChatId(),
                msg.getMessageChatN(),
                msg.getVersion(),
                msg.getPayload()
        );
    }

    @MessageMapping("/chat/retrieve")
    @SendTo("/topic/messages")
    public RetrieveMessageResponse retrieve(RetrieveMessageRequest request) {

        var messages = messageService.retrieve(
                request.chatId(),
                request.userId(),
                request.page(),
                request.size()
        );

        var items = messages.stream()
                .map(m -> new MessageResponse(
                        m.getId(),
                        m.getUserId(),
                        m.getChatId(),
                        m.getMessageChatN(),
                        m.getVersion(),
                        m.getPayload()
                ))
                .toList();

        return new RetrieveMessageResponse(request.page(), request.size(), items);
    }

}
