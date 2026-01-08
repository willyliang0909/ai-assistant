package com.willy.ai.assistant.model.dto.mapper;

import com.willy.ai.assistant.core.dto.command.TeamMembersInviteCommand;
import com.willy.ai.assistant.model.dto.request.TeamMembersInviteRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TeamMemberRequestMapper {

    TeamMemberRequestMapper INSTANCE = Mappers.getMapper(TeamMemberRequestMapper.class);

    @Mapping(source = "teamId", target = "teamId")
    TeamMembersInviteCommand toInviteCommand(TeamMembersInviteRequest request, String teamId);
}
