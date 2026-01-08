package com.willy.ai.assistant.db.model;

import lombok.Data;

import java.util.List;

@Data
public class ChatContentRequest {
    private List<ChatMessage.ContentItem> contents;
}
