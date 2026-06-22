package org.example.aiagent.repository;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryChatHistoryRepository implements ChatHistoryRepository {

    // type → chatId 列表
    private final Map<String, List<String>> store = new ConcurrentHashMap<>();

    @Override
    public void save(String type, String chatId) {
        if(!store.containsKey(type)) {
            store.put(type, new ArrayList<>());
        }
        List<String> chatIds = store.computeIfAbsent(type, k -> new ArrayList<>());
        // List<String> chatIds = store.get(type);
        if(chatIds.contains(chatId)) {
            return;
        }
        chatIds.add(chatId);
        //store.computeIfAbsent(type, k -> new ArrayList<>()).add(chatId);
    }

    @Override
    public List<String> getChatIds(String type) {
        List<String> chatIds = store.get(type);
                return chatIds == null ? new ArrayList<>() : chatIds;
        //return store.getOrDefault(type, List.of());
    }
}
