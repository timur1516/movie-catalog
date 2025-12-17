package ru.timur.moviehub.platform.websocket;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import ru.timur.moviehub.shared.notification.NotificationMessageType;
import ru.timur.moviehub.shared.notification.NotificationService;

import java.util.Map;

@Service
public class WebSocketNotificationService implements NotificationService {

    private final WebSocketService webSocketService;
    private final ObjectMapper objectMapper;

    public WebSocketNotificationService(WebSocketService webSocketService, ObjectMapper objectMapper) {
        this.webSocketService = webSocketService;
        this.objectMapper = objectMapper;
    }

    @Override
    public void notifyAll(NotificationMessageType type) {
        try {
            String message = objectMapper.writeValueAsString(Map.of("type", type.name()));
            webSocketService.broadcast(message);
        } catch (Exception ignored) {
        }
    }
}
