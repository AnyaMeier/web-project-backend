package ee.taltech.veebiarendus.backend.controller;

import ee.taltech.veebiarendus.backend.service.TicketService;
import org.springframework.web.bind.annotation.*;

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
}
