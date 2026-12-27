package com.smu.reservation.room.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.smu.reservation.room.dto.RoomResponse;
import com.smu.reservation.room.service.RoomService;

import java.util.List;

@RestController
public class RoomController {
    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    @GetMapping("/api/rooms")
    public List<RoomResponse> rooms() {
        return roomService.getRooms();
    }
}
