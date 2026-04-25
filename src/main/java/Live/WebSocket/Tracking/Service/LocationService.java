package Live.WebSocket.Tracking.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import Live.WebSocket.Tracking.Dto.Location;
import Live.WebSocket.Tracking.Controller.LocationWebSocketController;

@Service
public class LocationService {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Autowired
    private LocationWebSocketController socketController;

    // SAVE + BROADCAST
    public void saveLocation(Location dto) {
        String key = "location:" + dto.getUserId();

        // 1. Save in Redis
        redisTemplate.opsForValue().set(key, dto);

        // 2. Send real-time update via WebSocket
        socketController.sendLocation(dto);
    }

    // FETCH
    public Location getLocation(String userId) {
        return (Location) redisTemplate.opsForValue().get("location:" + userId);
    }
}