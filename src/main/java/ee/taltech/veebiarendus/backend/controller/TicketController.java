package ee.taltech.veebiarendus.backend.controller;

import ee.taltech.veebiarendus.backend.service.TicketService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("api/ticket")
@RestController
public class TicketController {
    public final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }


    @PostMapping
    public void addTicket(@RequestBody TicketDto ticket) {
        ticketService.addTicket(ticket);
    }

    @GetMapping("{id}")
    public TicketDto findTicketByID(@PathVariable Long id) {
        return ticketService.findTicketByID(id);
    }

    @GetMapping
    public List<TicketDto> findAllTickets() {
        return ticketService.findAllTickets();
    }

    @GetMapping("departure/{departure}")
    public List<TicketDto> findTicketsByDeparture(@PathVariable String departure) {
        return ticketService.findTicketsByDeparture(departure);
    }

    @GetMapping("destination/{destination}")
    public List<TicketDto> findTicketsByDestination(@PathVariable String destination) {
        return ticketService.findTicketsByDestination(destination);
    }

    @GetMapping("find/{departure}/{destination}")
    public List<TicketDto> findTicketsByDepAndDest(@PathVariable String departure, @PathVariable String destination) {
        return ticketService.findTicketsByDepAndDest(departure, destination);
    }


    @PutMapping("{id}")
    public void updateTicketInfo(@PathVariable Long id, @RequestBody TicketDto ticket) {
        ticketService.updateTicketInfo(id, ticket);
    }

    @DeleteMapping("{id}")
    public void deleteTicket(@PathVariable Long id) {
        ticketService.deleteTicket(id);
    }
}
