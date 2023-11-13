package ee.taltech.veebiarendus.backend.service;

import ee.taltech.veebiarendus.backend.controller.FlightDto;
import ee.taltech.veebiarendus.backend.controller.FlightMapper;
import ee.taltech.veebiarendus.backend.controller.TicketDto;
import ee.taltech.veebiarendus.backend.controller.TicketMapper;
import ee.taltech.veebiarendus.backend.entity.Airport;
import ee.taltech.veebiarendus.backend.entity.Flight;
import ee.taltech.veebiarendus.backend.entity.Ticket;
import ee.taltech.veebiarendus.backend.repository.AirportRepository;
import ee.taltech.veebiarendus.backend.repository.FlightRepository;
import ee.taltech.veebiarendus.backend.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class FlightorooService {
    private final FlightRepository flightRepository;
    private final AirportRepository airportRepository;
    private final TicketRepository ticketRepository;

    public void addFlight(FlightDto flight) {
        Flight entity = FlightMapper.INSTANCE.dtoToFlightEntity(flight);
        flightRepository.save(entity);
    }

    public FlightDto findFlightByID(Long id) {
        Flight flight = flightRepository.getReferenceById(id);
        return FlightMapper.INSTANCE.entityToFlightDto(flight);
    }

    public TicketDto findTicketByID(Long id) {
        if (!ticketRepository.existsById(id)) {
            Ticket ticket = new Ticket();
            return TicketMapper.INSTANCE.entityToTicketDto(ticket);
        }
        Ticket ticket = ticketRepository.getReferenceById(id);
        return TicketMapper.INSTANCE.entityToTicketDto(ticket);
    }

    public List<FlightDto> findAllFlights() {
        List<Flight> flights = flightRepository.findAll();
        return flights.stream().map(FlightMapper.INSTANCE::entityToFlightDto).toList();
    }
    public List<FlightDto> findFlightsByDeparture(String departure) {
        Airport airport = airportRepository.findAirportByName(departure);
        List<Flight> flights = flightRepository.findFlightByDeparture(airport.getId());
        return flights.stream().map(FlightMapper.INSTANCE::entityToFlightDto).toList();
    }

    public List<FlightDto> findFlightsByDestination(String destination) {
        Airport airport = airportRepository.findAirportByName(destination);
        List<Flight> flights = flightRepository.findFlightByDestination(airport.getId());
        return flights.stream().map(FlightMapper.INSTANCE::entityToFlightDto).toList();
    }

    public List<FlightDto> findFlightsByDepAndDest(String departure, String destination) {
        List<FlightDto> byDeparture = findFlightsByDeparture(departure);
        List<FlightDto> byDestination = findFlightsByDestination(destination);
        return byDeparture.stream().filter(byDestination::contains).toList();
    }

    public void updateFlightInfo(Long id, FlightDto flight) {
        Optional<Flight> entity = flightRepository.findById(id);
        if (entity.isPresent()) {
            entity.get().setDeparture(flight.getDeparture());
            entity.get().setDestination(flight.getDestination());
            flightRepository.save(entity.get());
        }
    }

    public void deleteFlight(Long id) {
        if (!flightRepository.existsById(id)) {
            throw new IllegalStateException("flight does not exist");
        }
        flightRepository.deleteById(id);
    }
}
