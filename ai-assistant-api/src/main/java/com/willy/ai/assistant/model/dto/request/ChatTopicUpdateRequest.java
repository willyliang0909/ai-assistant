package com.willy.ai.assistant.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ChatTopicUpdateRequest {
    @NotBlank
    private String topic;
}
