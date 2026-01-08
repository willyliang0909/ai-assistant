package com.willy.ai.assistant.auth;

import com.willy.ai.assistant.auth.util.JwtUtil;
import com.willy.ai.assistant.core.exception.EntityNotFoundException;
import com.willy.ai.assistant.db.model.auth.User;
import com.willy.ai.assistant.db.service.auth.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserService userService;

    public String login(String email, String password) {
        // 先驗證帳密，這裡簡化省略
        User user = userService
                .findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        // 登入成功產生token
        return JwtUtil.generateToken(user);
    }
}
