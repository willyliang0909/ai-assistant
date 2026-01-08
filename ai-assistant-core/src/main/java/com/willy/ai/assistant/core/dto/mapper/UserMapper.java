package com.willy.ai.assistant.core.dto.mapper;

import com.willy.ai.assistant.core.dto.response.UserDetailDto;
import com.willy.ai.assistant.core.dto.response.UserDto;
import com.willy.ai.assistant.core.dto.response.UserPermissionDto;
import com.willy.ai.assistant.core.service.UserManager;
import com.willy.ai.assistant.db.model.auth.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserMapper {

    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    UserDto toDto(User user);

    UserDetailDto toUserDetailDto(User user);

    @Mapping(source = "context.roles", target = "roles")
    @Mapping(source = "context.permissions", target = "permissions")
    UserPermissionDto toPermissionDto(User user, UserManager.UserRoleContext context);
}
