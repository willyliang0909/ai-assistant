package com.willy.ai.assistant.model.dto.request;

import com.willy.ai.assistant.db.model.Dataset;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DatasetCreateRequest {
    @NotBlank
    private String name;

    private String description;

    @NotNull
    private Dataset.AccessType accessType;
}
