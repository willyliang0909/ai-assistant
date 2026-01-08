package com.willy.ai.assistant.db.repository.auth;

import com.couchbase.client.java.query.QueryScanConsistency;
import com.willy.ai.assistant.db.model.auth.SystemRole;
import org.springframework.data.couchbase.repository.CouchbaseRepository;
import org.springframework.data.couchbase.repository.ScanConsistency;
import org.springframework.stereotype.Repository;

@Repository
@ScanConsistency(query = QueryScanConsistency.REQUEST_PLUS)
public interface SystemRoleRepository extends CouchbaseRepository<SystemRole, String> {
}
