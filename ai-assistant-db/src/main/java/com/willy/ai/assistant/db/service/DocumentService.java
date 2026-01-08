package com.willy.ai.assistant.db.service;

import com.willy.ai.assistant.db.model.Document;
import com.willy.ai.assistant.db.repository.DocumentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DocumentService extends CrudService<Document, String, DocumentRepository> {

    protected DocumentService(DocumentRepository repository) {
        super(repository);
    }

    public List<Document> findAllByDatasetId(String datasetId) {
        return repository.findAllByDatasetId(datasetId);
    }
}
