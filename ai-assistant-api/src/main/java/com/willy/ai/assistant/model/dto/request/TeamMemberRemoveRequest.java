package com.willy.ai.assistant.model.dto.request;

import jakarta.validation.constraints.NotEmpty;

import java.util.Set;

public record TeamMemberRemoveRequest(
        @NotEmpty
        Set<String> userIds
) {
}
