package com.willy.ai.assistant.db.repository;

import com.couchbase.client.java.query.QueryScanConsistency;
import com.willy.ai.assistant.db.model.Document;
import org.springframework.data.couchbase.repository.CouchbaseRepository;
import org.springframework.data.couchbase.repository.ScanConsistency;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@ScanConsistency(query = QueryScanConsistency.REQUEST_PLUS)
public interface DocumentRepository extends CouchbaseRepository<Document, String> {

    List<Document> findAllByDatasetId(String datasetId);
}
