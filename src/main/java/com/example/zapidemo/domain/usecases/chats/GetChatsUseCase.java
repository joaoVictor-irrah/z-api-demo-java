package com.example.zapidemo.domain.usecases.chats;

import com.example.zapidemo.data.services.ZApiHttpService;
import com.example.zapidemo.domain.entities.Chat;
import com.example.zapidemo.domain.repositories.ChatRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class GetChatsUseCase {

    private final ChatRepository chatRepository;
    private final ZApiHttpService zApiHttpService;

    public List<Chat> execute() {
        try {
            log.info("Fetching chats from Z-API");
            List<Map<String, Object>> chats = zApiHttpService.getList("/chats");
            
            if (chats != null && !chats.isEmpty()) {
                for (Map<String, Object> chatData : chats) {
                    String lid = chatData.get("lid") != null ? chatData.get("lid").toString() : null;
                    String phone = chatData.get("phone") != null ? chatData.get("phone").toString() : null;

                    if (lid == null && phone == null) {
                        continue;
                    }

                    boolean exists = false;
                    if (lid != null && chatRepository.findByLid(lid).isPresent()) {
                        exists = true;
                    }
                    if (!exists && phone != null && chatRepository.findByPhone(phone).isPresent()) {
                        exists = true;
                    }
                    
                    if (exists) {
                        continue;
                    }

                    String name = chatData.get("name") != null ? chatData.get("name").toString() : 
                                  (phone != null ? phone : lid);
                    
                    Chat newChat = new Chat(
                        UUID.randomUUID().toString(),
                        name,
                        phone != null ? phone : "",
                        lid != null ? lid : ""
                    );
                    
                    chatRepository.save(newChat);
                    log.info("Saved new chat: {}", name);
                }
            }
        } catch (Exception e) {
            log.error("Error fetching chats from Z-API, returning chats from database", e);
        }
        
        return chatRepository.findAll();
    }
}
