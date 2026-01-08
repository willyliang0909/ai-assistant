package com.willy.ai.assistant.exception;


public record ValidationError(
        String field,
        String message
) {
}
