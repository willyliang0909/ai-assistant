package com.willy.ai.assistant.db.model.dto;

import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Data
public class TeamMemberDto {

    private UserInfo user;

    private String teamId;

    private Set<String> teamRoles = new HashSet<>();
}
