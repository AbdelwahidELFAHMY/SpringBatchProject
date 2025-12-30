package com.example.batch_project.dto;

import lombok.Data;

@Data
public class JsonSpectatorDTO {

    private String spectatorId;
    private String matchId;
    private String entryTime;
    private String gate;
    private String ticketNumber;
    private Integer age;
    private String nationality;
    private String ticketType;
    private SeatLocation seatLocation;

    @Data
    public static class SeatLocation {
        private String tribune;
        private String bloc;
        private Integer rang;
        private Integer siege;
    }
}
