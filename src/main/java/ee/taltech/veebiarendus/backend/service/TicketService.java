package ee.taltech.veebiarendus.backend.service;

import ee.taltech.veebiarendus.backend.controller.TicketDto;
import ee.taltech.veebiarendus.backend.entity.Ticket;
import ee.taltech.veebiarendus.backend.repository.TicketRepository;
import org.springframework.stereotype.Service;

@Service
public class TicketService {
    private TicketRepository ticketRepository;

    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    public void addTicket(TicketDto ticket) {
        Ticket entity = new Ticket();
        entity.setDeparture(ticket.departure());
        entity.setDestination(ticket.destination());
        ticketRepository.save(entity);
    }

    public TicketDto findTicketByID(Long id) {
        Ticket ticket =ticketRepository.getReferenceById(id);
        return new TicketDto(ticket.getDeparture(), ticket.getDestination());
    }
}
