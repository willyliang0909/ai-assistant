package com.willy.ai.assistant.controller;

import com.willy.ai.assistant.common.annotation.CurrentUserId;
import com.willy.ai.assistant.core.dto.command.SendUserMessageCommand;
import com.willy.ai.assistant.core.service.chat.ChatService;
import com.willy.ai.assistant.db.model.ChatRecord;
import com.willy.ai.assistant.db.model.ChatTopic;
import com.willy.ai.assistant.db.service.ChatTopicService;
import com.willy.ai.assistant.model.dto.mapper.ChatTopicMapper;
import com.willy.ai.assistant.model.dto.mapper.MessageCommandMapper;
import com.willy.ai.assistant.model.dto.request.ChatMessageRequest;
import com.willy.ai.assistant.model.dto.request.ChatTopicCreateRequest;
import com.willy.ai.assistant.model.dto.request.ChatTopicUpdateRequest;
import com.willy.ai.assistant.model.dto.response.PageResponse;
import com.willy.ai.assistant.util.PageUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/ai/chat")
@RequiredArgsConstructor
public class AiChatController {

    private final ChatService chatService;
    private final ChatTopicService chatTopicService;

    @PostMapping("/topics")
    public ChatTopic createChatTopic(@CurrentUserId String userId, @RequestBody @Valid ChatTopicCreateRequest createRequest) {
        ChatTopic chatTopic = ChatTopicMapper.INSTANCE.toChatTopic(createRequest, userId);
        return chatTopicService.save(chatTopic);
    }

    @GetMapping("/topics")
    public PageResponse<ChatTopic> findAllChatTopicsByUser(
            @CurrentUserId String userId,
            @RequestParam(defaultValue = "") String topic,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "20") int limit,
            @RequestParam(defaultValue = "createdDateTime") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir
    ) {
        Pageable pageable = PageUtil.buildPageable(page, limit, sortBy, sortDir);
        var pageResult = chatTopicService.search(userId, topic, pageable);
        return PageResponse.of(pageResult);
    }

    @PatchMapping("/topics/{topicId}")
    public ChatTopic updateChatTopic(@CurrentUserId String userId, @RequestBody @Valid ChatTopicUpdateRequest updateRequest) {
        ChatTopic chatTopic = ChatTopicMapper.INSTANCE.toChatTopic(updateRequest, userId);
        return chatTopicService.save(chatTopic);
    }

    @PostMapping(value = "/topics/{topicId}/ask", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> sendMessageToBot(
            @CurrentUserId String userId,
            @PathVariable String topicId,
            @RequestBody @Valid ChatMessageRequest request
    ) {
        SendUserMessageCommand command = MessageCommandMapper.INSTANCE.toSendUserMessageCommand(request, topicId, userId);
        return chatService.performAiChatFlow(command);
    }

    @GetMapping("/topics/{topicId}/messages")
    public List<ChatRecord> findRecentChatRecord(
            @CurrentUserId String userId,
            @PathVariable String topicId,
            @RequestParam(required = false) String lastChatRecordId,
            @RequestParam(required = false) Integer limit
    ) {
        //check user is topic owner??
        return chatService
                .findRecordsByTopicBefore(topicId, lastChatRecordId, limit)
                .reversed();
    }

}
