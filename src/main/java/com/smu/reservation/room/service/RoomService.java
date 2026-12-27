package com.smu.reservation.room.service;

import org.springframework.stereotype.Service;
import com.smu.reservation.room.dto.RoomResponse;

import java.util.ArrayList;

@Service
public class RoomService {

    public RoomService() {}

    public ArrayList<RoomResponse> getRooms() {
        ArrayList<RoomResponse> rooms = new ArrayList<>();
        RoomResponse roomResponse = new RoomResponse(1L, "UB301", "레슨실17", "문화예술관", "지하 3층", "AVAILABLE");
        rooms.add(roomResponse);
        return rooms;
    }
}
