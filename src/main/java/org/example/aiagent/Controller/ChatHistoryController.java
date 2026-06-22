package org.example.aiagent.Controller;

import lombok.RequiredArgsConstructor;
import org.example.aiagent.entity.vo.MessageVO;
import org.example.aiagent.repository.ChatHistoryRepository;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.Message;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/ai/history")
public class ChatHistoryController {
    private final ChatMemory chatMemory;
    private final ChatHistoryRepository chatHistoryRepository;

    // 按业务类型查询会话ID列表
    @GetMapping("/{type}")
    public List<String> getChatIds(@PathVariable String type) {
        return chatHistoryRepository.getChatIds(type);
    }

    // 按 type + chatId 查聊天记录
    @GetMapping("/{type}/{chatId}")
    public List<MessageVO> getChatHistory(@PathVariable String type,
                                           @PathVariable String chatId) {
        // ChatMemory.get(会话ID) — 2.0.0 只要一个参数
        List<Message> messages = chatMemory.get(chatId);
        if (messages == null) {
            return List.of();
        }
        return messages.stream().map(MessageVO::new).toList();
    }
}

