package com.willy.ai.assistant.common.event.file;

import com.willy.ai.assistant.common.resource.file.FileInfo;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@SuperBuilder
public abstract class NewFileEvent {
    protected FileInfo fileInfo;
}
