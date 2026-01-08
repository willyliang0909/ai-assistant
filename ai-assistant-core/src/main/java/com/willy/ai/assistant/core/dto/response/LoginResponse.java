package com.willy.ai.assistant.core.dto.response;

public record LoginResponse(
        String token,
        UserPermissionDto user
) {
}
