package com.willy.ai.assistant.common.resource.file;

import com.willy.ai.assistant.common.resource.StorageType;
import lombok.Builder;

@Builder
public record FileInfo(
        String fileId,
        String fileName,
        String fullPath,
        long timestamp,
        StorageType storageType
) {
}
