package com.willy.ai.assistant.core.dto.command;

import java.util.Set;

public record TeamRoleCreateCommand(
        String teamId,
        String name,
        String description,
        Set<String> permissions
) {
}
