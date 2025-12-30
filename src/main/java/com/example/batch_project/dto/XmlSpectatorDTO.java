package com.example.batch_project.dto;


import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Data;

@XmlRootElement(name = "spectatorEntry")
@XmlAccessorType(XmlAccessType.FIELD)
@Data
public class XmlSpectatorDTO {

    @XmlElement
    private String spectatorId;

    @XmlElement
    private String matchId;

    @XmlElement
    private String entryTime;

    @XmlElement
    private String gate;

    @XmlElement
    private String ticketNumber;

    @XmlElement
    private Integer age;

    @XmlElement
    private String nationality;

    @XmlElement
    private String ticketType;

    @XmlElement(name = "seatLocation")
    private SeatLocation seatLocation;

    @XmlAccessorType(XmlAccessType.FIELD)
    @Data
    public static class SeatLocation {
        @XmlElement private String tribune;
        @XmlElement private String bloc;
        @XmlElement private Integer rang;
        @XmlElement private Integer siege;
    }
}
