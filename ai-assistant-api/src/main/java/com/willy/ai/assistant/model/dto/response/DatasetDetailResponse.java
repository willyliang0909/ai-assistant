package com.willy.ai.assistant.model.dto.response;

import com.willy.ai.assistant.db.model.Dataset;
import com.willy.ai.assistant.db.model.Document;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class DatasetDetailResponse {
    private Dataset dataset;
    private List<Document> documents;
}
