package com.smu.reservation.room.dto;

public class RoomResponse {
    private Long id;
    private String number;      // UB301, M014 등
    private String name;        // 레슨실17, 합주실, 합창실, 금관 등
    private String building;    // 문화예술관 or 월해관
    private String floor;       // 지하 3층
    private String status;      // AVAILABLE

    public RoomResponse(Long id, String number, String name, String building, String floor, String status) {
        this.id = id;
        this.number = number;
        this.name = name;
        this.building = building;
        this.floor = floor;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getNumber() {
        return number;
    }

    public String getName() {
        return name;
    }

    public String getBuilding() {
        return building;
    }

    public String getFloor() {
        return floor;
    }

    public String getStatus() {
        return status;
    }
}
