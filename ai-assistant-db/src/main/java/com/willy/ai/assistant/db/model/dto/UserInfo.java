package com.willy.ai.assistant.db.model.dto;

import com.willy.ai.assistant.common.UserStatus;
import lombok.Data;

@Data
public class UserInfo {
    private String id;
    private String name;
    private String email;
    private UserStatus status;
}
