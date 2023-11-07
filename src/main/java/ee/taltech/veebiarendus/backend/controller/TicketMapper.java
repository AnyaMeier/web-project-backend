package ee.taltech.veebiarendus.backend.controller;

import ee.taltech.veebiarendus.backend.entity.Ticket;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface TicketMapper {

    TicketMapper INSTANCE = Mappers.getMapper(TicketMapper.class);

    TicketDto entityToTicketDto(Ticket entity);
    Ticket dtoToTicketEntity(TicketDto dto);
}
