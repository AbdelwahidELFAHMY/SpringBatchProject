package com.example.batch_project.mappers;

import com.example.batch_project.dto.JsonSpectatorDTO;
import com.example.batch_project.dto.XmlSpectatorDTO;

public class SpectatorMapper {

    public static JsonSpectatorDTO jsonToXml(XmlSpectatorDTO xml) {
        JsonSpectatorDTO dto = new JsonSpectatorDTO();

        dto.setSpectatorId(xml.getSpectatorId());
        dto.setMatchId(xml.getMatchId());
        dto.setEntryTime(xml.getEntryTime());
        dto.setGate(xml.getGate());
        dto.setTicketNumber(xml.getTicketNumber());
        dto.setAge(xml.getAge());
        dto.setNationality(xml.getNationality());
        dto.setTicketType(xml.getTicketType());

        if (xml.getSeatLocation() != null) {
            JsonSpectatorDTO.SeatLocation seat = new JsonSpectatorDTO.SeatLocation();
            seat.setTribune(xml.getSeatLocation().getTribune());
            seat.setBloc(xml.getSeatLocation().getBloc());
            seat.setRang(xml.getSeatLocation().getRang());
            seat.setSiege(xml.getSeatLocation().getSiege());
            dto.setSeatLocation(seat);
        }

        return dto;
    }
}
