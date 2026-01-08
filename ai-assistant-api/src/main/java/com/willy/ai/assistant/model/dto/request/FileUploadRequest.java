package com.willy.ai.assistant.model.dto.request;

import com.willy.ai.assistant.common.resource.Permission;
import lombok.Getter;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotNull;

@Getter
@Setter
public class FileUploadRequest {
    @NotNull(message = "File must not be null")
    private MultipartFile file;

    @NotNull(message = "Permission must not be null")
    private Permission permission;
}

