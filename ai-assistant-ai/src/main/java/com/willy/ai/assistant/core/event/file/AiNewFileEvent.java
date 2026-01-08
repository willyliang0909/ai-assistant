package com.willy.ai.assistant.core.event.file;

public interface AiNewFileEvent {
    void setDatasetId(String id);
    String getDatasetId();

    void setDocumentId(String id);
    String getDocumentId();
}
