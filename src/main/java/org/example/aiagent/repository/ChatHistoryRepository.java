package org.example.aiagent.repository;

import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChatHistoryRepository {
    //@param Type 业务类型
     //ChatId 会话id
    void save(String type,String chatId);
    //获取会话id列表
    //return 会话id列表
    List<String> getChatIds(String type);
}
