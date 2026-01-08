package com.willy.ai.assistant.core.dto.command;



public record UserActivateCommand(
        String id,
        String name,
        String password,
        String passwordConfirm,
        String token
) {
}
