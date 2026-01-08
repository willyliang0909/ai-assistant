package com.willy.ai.assistant.db.service.auth;

import com.willy.ai.assistant.db.model.auth.Team;
import com.willy.ai.assistant.db.repository.auth.TeamRepository;
import com.willy.ai.assistant.db.service.CrudService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class TeamService extends CrudService<Team, String, TeamRepository> {

    protected TeamService(TeamRepository repository) {
        super(repository);
    }

    public List<Team> findAllByIdWithSort(Set<String> ids) {
        return repository.findAllWithSort(ids);
    }

    public List<Team> findAllWithSort() {
        return repository.findAllWithSort();
    }
}
