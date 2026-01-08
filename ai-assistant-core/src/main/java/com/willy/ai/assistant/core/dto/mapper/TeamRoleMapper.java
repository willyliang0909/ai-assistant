package com.willy.ai.assistant.core.dto.mapper;

import com.willy.ai.assistant.core.dto.command.TeamRoleCreateCommand;
import com.willy.ai.assistant.core.dto.command.TeamRoleUpdateCommand;
import com.willy.ai.assistant.db.model.dto.TeamRoleDto;
import com.willy.ai.assistant.db.model.auth.TeamRole;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TeamRoleMapper {

    TeamRoleMapper INSTANCE = Mappers.getMapper(TeamRoleMapper.class);

    @Mapping(target = "userCount", constant = "0")
    TeamRoleDto toDto(TeamRole teamRole);

    @Mapping(source = "userCount", target = "userCount")
    TeamRoleDto toDto(TeamRole teamRole, Integer userCount);

    TeamRole toTeamRole(TeamRoleCreateCommand command);

    TeamRole toTeamRole(@MappingTarget TeamRole role, TeamRoleUpdateCommand command);
}
