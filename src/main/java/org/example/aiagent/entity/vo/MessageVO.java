package org.example.aiagent.entity.vo;

import lombok.Data;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.MessageType;
@Data
public class MessageVO {
    private String role;
    private String content;

    public MessageVO(Message message) {
        // 判断消息类型
        if (message.getMessageType() == MessageType.USER) {
            this.role = "user";
        } else if (message.getMessageType() == MessageType.ASSISTANT) {
            this.role = "assistant";
        } else {
            this.role = "system";
        }
        // 取出消息文本内容
        this.content = message.getText();
    }

    // getter / setter
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}
