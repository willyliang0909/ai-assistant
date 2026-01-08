package com.willy.ai.assistant.db.service;

import com.willy.ai.assistant.db.model.ChatMessage;
import com.willy.ai.assistant.db.repository.ChatMessageRepository;
import org.springframework.stereotype.Service;

@Service
public class ChatMessageService extends CrudService<ChatMessage, String, ChatMessageRepository>{

    protected ChatMessageService(ChatMessageRepository repository) {
        super(repository);
    }

    public ChatMessage createMessage(ChatMessage chatMessage) {
        return repository.save(chatMessage);
    }
}
