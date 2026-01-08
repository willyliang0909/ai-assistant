package com.willy.ai.assistant.core.dto.response;

public record TeamInviteCandidateDto (
        String id,
        String name,
        String email,
        boolean isMember
) {}