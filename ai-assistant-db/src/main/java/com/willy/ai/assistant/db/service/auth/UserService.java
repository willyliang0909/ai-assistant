package com.willy.ai.assistant.db.service.auth;

import com.willy.ai.assistant.db.model.auth.User;
import com.willy.ai.assistant.db.repository.auth.UserRepository;
import com.willy.ai.assistant.db.service.CrudService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService extends CrudService<User, String, UserRepository> {

    protected UserService(UserRepository repository) {
        super(repository);
    }

    public Optional<User> findByEmail(String email) {
        return repository.findByEmail(email);
    }

    public List<User> search(String filter, int limit) {
        return repository.search(Optional.ofNullable(filter).orElse(""), limit);
    }

    public Page<User> searchByCriteria(String filter, Pageable pageable) {
        return repository.searchByCriteria(filter, pageable);
    }
}
