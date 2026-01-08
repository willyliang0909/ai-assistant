package com.willy.ai.assistant.controller;

import com.willy.ai.assistant.core.tool.ChatToolService;
import com.willy.ai.assistant.core.tool.ToolInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/tool")
@Slf4j
public class ToolController {

    @Autowired
    private ChatToolService chatService;

    @Autowired
    private ApplicationContext applicationContext;

    @PostMapping("/message")
    public ResponseEntity<String> sendMessage(@RequestBody String request) {

        try {
            String response = chatService.chat(request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("聊天請求處理失敗", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("處理請求時發生錯誤: " + e.getMessage());
        }
    }

    /**
     * 取得用戶可用的工具清單
     */
    @GetMapping("/tools")
    public ResponseEntity<List<ToolInfo>> getAvailableTools() {
        try {
            List<ToolInfo> tools = chatService.getAvailableTools();
            return ResponseEntity.ok(tools);
        } catch (Exception e) {
            log.error("取得工具清單失敗", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}