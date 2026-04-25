package Live.WebSocket.Tracking.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import Live.WebSocket.Tracking.Dto.Location;

@Controller
public class LocationWebSocketController {

        @Autowired
    private SimpMessagingTemplate messagingTemplate;

    public void sendLocation(Location dto) {
        messagingTemplate.convertAndSend(
            "/topic/location/" + dto.getUserId(),
            dto
        );
    }
}
