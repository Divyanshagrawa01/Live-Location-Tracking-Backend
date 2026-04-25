package Live.WebSocket.Tracking.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import Live.WebSocket.Tracking.Dto.Location;
import Live.WebSocket.Tracking.Service.LocationService;


@Controller
@RequestMapping("/api/location")
public class LocationController {

     @Autowired
    private LocationService locationService;

    @PostMapping("/update")
    public ResponseEntity<?> updateLocation(@RequestBody Location dto) {
        locationService.saveLocation(dto);
        return ResponseEntity.ok("Updated");
    }
}
