package com.willy.ai.assistant.core.dto.command;

import java.util.Set;

public record TeamMembersInviteCommand(
        String teamId,
        Set<String> userIds,
        Set<String> roleIds,
        Set<String> inviteEmails
) {
}
