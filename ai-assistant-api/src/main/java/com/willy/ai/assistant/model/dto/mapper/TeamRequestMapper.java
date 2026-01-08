package com.willy.ai.assistant.model.dto.mapper;

import com.willy.ai.assistant.core.dto.command.TeamCreateCommand;
import com.willy.ai.assistant.model.dto.request.TeamCreateRequest;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TeamRequestMapper {

    TeamRequestMapper INSTANCE = Mappers.getMapper(TeamRequestMapper.class);

    TeamCreateCommand toCreateTeamCommand(TeamCreateRequest createRequest);
}
