package com.willy.ai.assistant.db.service.auth;

import com.willy.ai.assistant.db.model.auth.SystemRole;
import com.willy.ai.assistant.db.repository.auth.SystemRoleRepository;
import com.willy.ai.assistant.db.service.CrudService;
import org.springframework.stereotype.Service;

@Service
public class SystemRoleService extends CrudService<SystemRole, String, SystemRoleRepository> {

    protected SystemRoleService(SystemRoleRepository repository) {
        super(repository);
    }
}
