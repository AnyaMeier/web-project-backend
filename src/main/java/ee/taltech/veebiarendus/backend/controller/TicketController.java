package ee.taltech.veebiarendus.backend.controller;

import ee.taltech.veebiarendus.backend.service.TicketService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TicketController {
    public TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }


    @PostMapping("/ticket")
    public void addTicket(@RequestBody TicketDto ticket) {
        ticketService.addTicket(ticket);
    }

    @GetMapping("/ticket/{id}")
    public TicketDto findTicketByID(@PathVariable Long id) {
        return ticketService.findTicketByID(id);
    }

    @GetMapping("/ticket")
    public List<TicketDto> findAllTickets() {
        return ticketService.findAllTickets();
    }

    @GetMapping("/ticket/departure/{departure}")
    public List<TicketDto> findTicketsByDeparture(@PathVariable String departure) {
        return ticketService.findTicketsByDeparture(departure);
    }

    @GetMapping("ticket/destination/{destination}")
    public List<TicketDto> findTicketsByDestination(@PathVariable String destination) {
        return ticketService.findTicketsByDestination(destination);
    }


    @PutMapping("ticket/{id}")
    public void updateTicketInfo(@PathVariable Long id, @RequestBody TicketDto ticket) {
        ticketService.updateTicketInfo(id, ticket);
    }

    @DeleteMapping("ticket/{id}")
    public void deleteTicket(@PathVariable Long id) {
        ticketService.deleteTicket(id);
    }
}
