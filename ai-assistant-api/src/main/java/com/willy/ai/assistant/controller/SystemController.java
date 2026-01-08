package com.willy.ai.assistant.controller;

import com.willy.ai.assistant.core.dto.mapper.TeamRoleMapper;
import com.willy.ai.assistant.db.model.dto.TeamRoleDto;
import com.willy.ai.assistant.db.service.auth.TeamRoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/system")
@RequiredArgsConstructor
public class SystemController {

    private final TeamRoleService teamRoleService;

    @GetMapping("/team-role-templates")
    public List<TeamRoleDto> getSystemTeamRoles() {
        return teamRoleService
                .findSystemTeamRole().stream()
                .map(TeamRoleMapper.INSTANCE::toDto)
                .toList();
    }


}
