package com.willy.ai.assistant.controller;

import com.willy.ai.assistant.auth.util.PermissionUtil;
import com.willy.ai.assistant.core.dto.response.TeamInviteCandidateDto;
import com.willy.ai.assistant.core.service.TeamMemberManager;
import com.willy.ai.assistant.db.model.auth.TeamMembership;
import com.willy.ai.assistant.db.model.dto.TeamMemberDto;
import com.willy.ai.assistant.db.service.auth.TeamMembershipService;
import com.willy.ai.assistant.model.dto.mapper.TeamMemberRequestMapper;
import com.willy.ai.assistant.model.dto.request.TeamMemberRoleUpdateRequest;
import com.willy.ai.assistant.model.dto.request.TeamMembersInviteRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Set;

import static com.willy.ai.assistant.auth.permission.SystemPermission.SYSTEM_TEAM_MANAGE;
import static com.willy.ai.assistant.auth.permission.TeamPermission.TEAM_MEMBERS_MANAGE;

@RestController
@RequestMapping("/api/v1/teams/{teamId}/members")
@RequiredArgsConstructor
public class TeamMemberController {

    private final TeamMemberManager teamMemberManager;
    private final TeamMembershipService teamMembershipService;

    @GetMapping
    public List<TeamMemberDto> teamMembers(@PathVariable String teamId) {
        return teamMemberManager.getTeamMembers(teamId);
    }

    @PostMapping("/invitations")
    public List<TeamMembership> inviteMembers(
            @PathVariable String teamId,
            @RequestBody @Valid TeamMembersInviteRequest inviteRequest
    ) {
        var command = TeamMemberRequestMapper.INSTANCE.toInviteCommand(inviteRequest, teamId);
        return teamMemberManager.inviteMembers(command);
    }

    @GetMapping("/invite-candidates")
    public List<TeamInviteCandidateDto> searchInviteCandidates(
            @PathVariable String teamId,
            @RequestParam(required = false, defaultValue = "") String filter,
            @RequestParam(required = false, defaultValue = "20") int limit
    ) {
        return teamMemberManager.searchInviteCandidates(teamId, filter, limit);
    }

    @PatchMapping("/{userId}/roles")
    public List<TeamMemberDto> updateMemberRole(
            @PathVariable String teamId,
            @PathVariable String userId,
            @RequestBody @Valid TeamMemberRoleUpdateRequest updateRequest
    ) {
        teamMemberManager.updateTeamMemberRoles(teamId, userId, updateRequest.roles());
        return teamMembershipService.findDtoByTeamIdAndUserId(teamId, userId);
    }


    @DeleteMapping("/{userId}")
    public void removeMembers(
            @PathVariable String teamId,
            @PathVariable String userId
    ) {
        PermissionUtil.checkAnyPermission(Set.of(
                SYSTEM_TEAM_MANAGE.getCode(),
                TEAM_MEMBERS_MANAGE.getCodeWithTeamId(teamId)
        ));
        teamMemberManager.removeMember(teamId, userId);
    }


}
