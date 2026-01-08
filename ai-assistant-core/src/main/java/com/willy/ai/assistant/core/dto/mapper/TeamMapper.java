package com.willy.ai.assistant.core.dto.mapper;

import com.willy.ai.assistant.core.dto.command.TeamCreateCommand;
import com.willy.ai.assistant.db.model.dto.TeamDetailDto;
import com.willy.ai.assistant.core.dto.response.TeamListDto;
import com.willy.ai.assistant.db.model.auth.Team;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TeamMapper {

    TeamMapper INSTANCE = Mappers.getMapper(TeamMapper.class);

    Team toTeam(TeamCreateCommand teamCreateCommand);

    @Mapping(source = "userCount", target = "userCount")
    @Mapping(source = "isOwner", target = "isOwner")
    TeamListDto toListDto(Team team, boolean isOwner, boolean isMember, Integer userCount);

    TeamDetailDto toDetailDto(Team team);
}
