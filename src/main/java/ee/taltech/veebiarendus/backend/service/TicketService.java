package ee.taltech.veebiarendus.backend.service;

import ee.taltech.veebiarendus.backend.controller.TicketDto;
import ee.taltech.veebiarendus.backend.controller.TicketMapper;
import ee.taltech.veebiarendus.backend.entity.Ticket;
import ee.taltech.veebiarendus.backend.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TicketService {
    private final TicketRepository ticketRepository;

    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    public void addTicket(TicketDto ticket) {
        Ticket entity = TicketMapper.INSTANCE.dtoToTicketEntity(ticket);
        ticketRepository.save(entity);
    }

    public TicketDto findTicketByID(Long id) {
        Ticket ticket = ticketRepository.getReferenceById(id);
        return TicketMapper.INSTANCE.entityToTicketDto(ticket);
    }

    public List<TicketDto> findAllTickets() {
        List<Ticket> tickets = ticketRepository.findAll();
        return tickets.stream().map(TicketMapper.INSTANCE::entityToTicketDto).toList();
    }
    public List<TicketDto> findTicketsByDeparture(String departure) {
        List<Ticket> tickets = ticketRepository.findTicketByDeparture(departure);
        return tickets.stream().map(TicketMapper.INSTANCE::entityToTicketDto).toList();
    }

    public List<TicketDto> findTicketsByDestination(String destination) {
        List<Ticket> tickets = ticketRepository.findTicketByDestination(destination);
        return tickets.stream().map(TicketMapper.INSTANCE::entityToTicketDto).toList();
    }

    public List<TicketDto> findTicketsByDepAndDest(String departure, String destination) {
        List<TicketDto> byDeparture = findTicketsByDeparture(departure);
        List<TicketDto> byDestination = findTicketsByDestination(destination);
        return byDeparture.stream().filter(byDestination::contains).toList();
    }

    public void updateTicketInfo(Long id, TicketDto ticket) {
        Optional<Ticket> entity = ticketRepository.findById(id);
        if (entity.isPresent()) {
            entity.get().setDeparture(ticket.getDeparture());
            entity.get().setDestination(ticket.getDestination());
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
