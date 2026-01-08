package com.willy.ai.assistant.core.dto.command;

public record TeamCreateCommand(
        String name,
        String ownerEmail
) {
}
