package Live.WebSocket.Tracking.Dto;

import java.io.Serializable;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Location implements Serializable{

    private String userId;
    private Double latitude;
    private Double longitude;
}
