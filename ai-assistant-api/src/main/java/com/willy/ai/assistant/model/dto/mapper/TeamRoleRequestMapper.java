package com.willy.ai.assistant.model.dto.mapper;

import com.willy.ai.assistant.core.dto.command.TeamRoleCreateCommand;
import com.willy.ai.assistant.core.dto.command.TeamRoleUpdateCommand;
import com.willy.ai.assistant.model.dto.request.TeamRoleCreateRequest;
import com.willy.ai.assistant.model.dto.request.TeamRoleUpdateRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TeamRoleRequestMapper {

    TeamRoleRequestMapper INSTANCE = Mappers.getMapper(TeamRoleRequestMapper.class);

    @Mapping(source = "teamId", target = "teamId")
    TeamRoleCreateCommand toCreateTeamRoleCommand(TeamRoleCreateRequest createRequest, String teamId);

    @Mapping(source = "teamId", target = "teamId",
    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    TeamRoleUpdateCommand toTeamRoleUpdateCommand(TeamRoleUpdateRequest updateRequest, String teamId);

}
