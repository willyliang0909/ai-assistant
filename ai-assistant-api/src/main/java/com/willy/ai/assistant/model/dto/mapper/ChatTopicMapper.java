package com.willy.ai.assistant.model.dto.mapper;

import com.willy.ai.assistant.db.model.ChatTopic;
import com.willy.ai.assistant.model.dto.request.ChatTopicCreateRequest;
import com.willy.ai.assistant.model.dto.request.ChatTopicUpdateRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ChatTopicMapper {

    ChatTopicMapper INSTANCE = Mappers.getMapper(ChatTopicMapper.class);

    @Mapping(source = "userId", target = "userId")
    ChatTopic toChatTopic(ChatTopicCreateRequest createRequest, String userId);

    @Mapping(source = "userId", target = "userId")
    ChatTopic toChatTopic(ChatTopicUpdateRequest updateRequest, String userId);
}
