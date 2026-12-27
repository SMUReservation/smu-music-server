package com.smu.reservation.room.service;

import com.smu.reservation.room.entity.Room;
import com.smu.reservation.room.repository.RoomRepository;
import org.springframework.stereotype.Service;
import com.smu.reservation.room.dto.RoomResponse;

import java.util.ArrayList;
import java.util.List;

@Service
public class RoomService {
    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public List<RoomResponse> getRooms() {
        List<Room> rooms = roomRepository.findAllByOrderByNumberAsc();
        List<RoomResponse> roomResponses = new ArrayList<>();

        for (Room room : rooms) {
            roomResponses.add(new RoomResponse(
                    room.getId(),
                    room.getNumber(),
                    room.getName(),
                    room.getBuilding(),
                    room.getFloor(),
                    room.getStatus()));
        }

        return roomResponses;
    }
}
