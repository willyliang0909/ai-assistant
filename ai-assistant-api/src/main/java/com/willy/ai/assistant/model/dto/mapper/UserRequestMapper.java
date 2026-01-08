package com.willy.ai.assistant.model.dto.mapper;

import com.willy.ai.assistant.core.dto.command.UserActivateCommand;
import com.willy.ai.assistant.model.dto.request.UserActivateRequest;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserRequestMapper {

    UserRequestMapper INSTANCE = Mappers.getMapper(UserRequestMapper.class);

    UserActivateCommand toUserActivateCommand(UserActivateRequest request);
}
