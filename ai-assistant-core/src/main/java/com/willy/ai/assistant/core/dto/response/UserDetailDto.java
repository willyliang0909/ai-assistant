package com.willy.ai.assistant.core.dto.response;

import com.willy.ai.assistant.common.UserStatus;

import java.util.Set;

public record UserDetailDto(
        String id,
        String name,
        String email,
        UserStatus status,
        Set<String> systemRoles,
        Set<String> teamMembershipIds
) {
}
