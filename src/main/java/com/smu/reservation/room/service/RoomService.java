package com.smu.reservation.room.service;

import org.springframework.stereotype.Service;
import com.smu.reservation.room.dto.RoomResponse;

import java.util.ArrayList;
import java.util.List;

@Service
public class RoomService {

    public RoomService() {}

    public List<RoomResponse> getRooms() {
        List<RoomResponse> rooms = new ArrayList<>();
        rooms.add(new RoomResponse(1L, "UB301", "레슨실17", "문화예술관", "지하 3층", "AVAILABLE"));
        rooms.add(new RoomResponse(2L, "UB403", "레슨실6", "문화예술관", "지하 3층", "AVAILABLE"));
        rooms.add(new RoomResponse(3L, "UB409", "합창실", "문화예술관", "지하 4층", "CLOSED"));
        rooms.add(new RoomResponse(4L, "M013", "", "월해관", "지하 1층", "AVAILABLE"));
        rooms.add(new RoomResponse(5L, "M014", "", "월해관", "지하 1층", "AVAILABLE"));
        return rooms;
    }
}
