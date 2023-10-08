package ee.taltech.veebiarendus.backend.service;

import ee.taltech.veebiarendus.backend.controller.TicketDto;
import ee.taltech.veebiarendus.backend.entity.Ticket;
import ee.taltech.veebiarendus.backend.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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
        Ticket ticket = ticketRepository.getReferenceById(id);
        return new TicketDto(ticket.getDeparture(), ticket.getDestination());
    }

    public List<TicketDto> findAllTickets() {
        List<Ticket> tickets = ticketRepository.findAll();
        List<TicketDto> ticketDTOs = new ArrayList<>();
        for (Ticket ticket : tickets) {
            ticketDTOs.add(new TicketDto(ticket.getDeparture(), ticket.getDestination()));
        }
        return ticketDTOs;
    }
    public List<TicketDto> findTicketsByDeparture(String departure) {
        List<Ticket> tickets = ticketRepository.findTicketByDeparture(departure);
        List<TicketDto> ticketDTOs = new ArrayList<>();
        for (Ticket ticket : tickets) {
            ticketDTOs.add(new TicketDto(ticket.getDeparture(), ticket.getDestination()));
        }
        return ticketDTOs;
    }

    public List<TicketDto> findTicketsByDestination(String destination) {
        List<Ticket> tickets = ticketRepository.findTicketByDestination(destination);
        List<TicketDto> ticketDtoList = new ArrayList<>();
        for (Ticket t : tickets) {
            ticketDtoList.add(new TicketDto(t.getDeparture(), t.getDestination()));
        }
        return ticketDtoList;
    }

    public void updateTicketInfo(Long id, TicketDto ticket) {
        Optional<Ticket> entity = ticketRepository.findById(id);
        if (entity.isPresent()) {
            entity.get().setDeparture(ticket.departure());
            entity.get().setDestination(ticket.destination());
            ticketRepository.save(entity.get());
        }
    }

    public void deleteTicket(Long id) {
        if (!ticketRepository.existsById(id)) {
            throw new IllegalStateException("ticket does not exist");
        }
        ticketRepository.deleteById(id);
    }

}
