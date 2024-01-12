package ee.taltech.veebiarendus.backend.controller;

import ee.taltech.veebiarendus.backend.service.FlightorooService;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequestMapping("api/flight")
@RestController
@RequiredArgsConstructor
public class FlightController {
    public final FlightorooService flightorooService;

    @GetMapping("/hello")
    public String hello() {
        return "hello";
    }

    @PostMapping("user")
    public void createUser(@RequestBody UserDto body) {
        flightorooService.createUser(body);
    }

    @PostMapping("login")
    public String login(@RequestBody UserDto body) {
        return flightorooService.login(body);
    }

    @PostMapping
    public void addFlight(@RequestBody FlightDto flight) {
        flightorooService.addFlight(flight);
    }

    @GetMapping("{id}")
    public FlightDto findFlightByID(@PathVariable Long id) {
        return flightorooService.findFlightByID(id);
    }

    @GetMapping
    public List<FlightDto> findAllFlights(
            @RequestParam(name = "page", required = false, defaultValue = "0") int page,
            @RequestParam(name = "size", required = false, defaultValue = "5") int size,
            @RequestParam(name = "sort", required = false, defaultValue = "departuredate") String sortField,
            @RequestParam(name = "order", required = false, defaultValue = "asc") String sortOrder) {
        return flightorooService.findAllFlights(page, size, sortField, sortOrder);
    }

    @GetMapping("departure/{departure}")
    public List<FlightDto> findFlightsByDeparture(@PathVariable String departure) {
        return flightorooService.findFlightsByDeparture(departure);
    }

    @GetMapping("destination/{destination}")
    public List<FlightDto> findFlightsByDestination(@PathVariable String destination) {
        return flightorooService.findFlightsByDestination(destination);
    }

    @GetMapping("find/{departure}/{destination}")
    public List<FlightDto> findFlightsByDepAndDest(@PathVariable String departure, @PathVariable String destination) {
        return flightorooService.findFlightsByDepAndDest(departure, destination);
    }

    @PutMapping("{id}")
    public void updateFlightInfo(@PathVariable Long id, @RequestBody FlightDto flight) {
        flightorooService.updateFlightInfo(id, flight);
    }

    @DeleteMapping("{id}")
    public void deleteFlight(@PathVariable Long id) {
        flightorooService.deleteFlight(id);
    }

    @GetMapping("ticket/{id}")
    public TicketDto findTicketByID(@PathVariable Long id) {
        return flightorooService.findTicketByID(id);
    }

    @GetMapping("/cat")
    public String getCatFact() {
        return flightorooService.getCatFact();
    }

    @GetMapping("/amount")
    public int getNumberOfFlights() {
        return flightorooService.getNumberOfFlights();
    }

    @PostMapping("/book/{id}")
    public void bookTicket(@PathVariable Long id) {
        flightorooService.bookTicket(id);
    }

    @GetMapping("/bookings/{username}")
    public List<BookingDto> findUsersBookings(@PathVariable String username) {
        return flightorooService.findUserBookings(username);
    }
}
