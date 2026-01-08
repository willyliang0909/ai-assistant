package com.willy.ai.assistant.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ChatTopicCreateRequest {
    @NotBlank
    private String topic;
}
