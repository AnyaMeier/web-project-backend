package ee.taltech.veebiarendus.backend.service;

import ee.taltech.veebiarendus.backend.api.CatFactDto;
import ee.taltech.veebiarendus.backend.controller.*;
import ee.taltech.veebiarendus.backend.entity.Airport;
import ee.taltech.veebiarendus.backend.entity.Flight;
import ee.taltech.veebiarendus.backend.entity.Ticket;
import ee.taltech.veebiarendus.backend.entity.User;
import ee.taltech.veebiarendus.backend.exception.ApplicationException;
import ee.taltech.veebiarendus.backend.repository.AirportRepository;
import ee.taltech.veebiarendus.backend.repository.FlightRepository;
import ee.taltech.veebiarendus.backend.repository.TicketRepository;
import ee.taltech.veebiarendus.backend.repository.UserRepository;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.*;

import lombok.RequiredArgsConstructor;
import org.springframework.web.client.RestTemplate;

@Slf4j
@RequiredArgsConstructor
@Service
public class FlightorooService {
    private final FlightRepository flightRepository;
    private final AirportRepository airportRepository;
    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;
    private final Key jwtSecretKey = Keys.hmacShaKeyFor("Super-duper secret key that nobody knows, not even me".getBytes());
    private final PasswordEncoder passwordEncoder;
    private final RestTemplate restTemplate;

    public void createUser(UserDto body) throws ApplicationException {
        if (userRepository.existsByUsername(body.getUsername())) {
            throw new ApplicationException("User already exists.");
        }

        User entity = UserMapper.INSTANCE.dtoToUserEntity(body);
        entity.setPassword(passwordEncoder.encode(body.getPassword()));
        userRepository.save(entity);
    }

    public String login(UserDto body) throws ApplicationException {
        if (!userRepository.existsByUsername(body.getUsername())) {
            throw new ApplicationException("User does not exist.");
        }
        String encodedPassword = userRepository.findUserByName(body.getUsername()).getPassword();
        boolean correctPassword = passwordEncoder.matches(body.getPassword(), encodedPassword);
        if (!correctPassword) {
            throw new ApplicationException("Wrong username or password.");
        }
        Map<String, Object> claims = new HashMap<>();
        claims.put("username", body.getUsername());
        return Jwts.builder()
                .setSubject("flightoroo.hopto.org")
                .addClaims(claims)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24))
                .signWith(jwtSecretKey, SignatureAlgorithm.HS256)
                .compact();
    }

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

    public List<FlightDto> findAllFlights(int page, int size, String sortField, String sortOrder) {
        if (sortField.equals("departure")) {
            sortField = "departureAirport";
        } else if (sortField.equals("destination")){
            sortField = "destinationAirport";
        }
        Sort sort = Sort.by(Sort.Direction.fromString(sortOrder), sortField);
        Pageable pageRequest = PageRequest.of(page, size, sort);
        Page<Flight> flights = flightRepository.findAll(pageRequest);
        return flights.getContent().stream().map(FlightMapper.INSTANCE::entityToFlightDto).toList();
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
            entity.get().setDepartureAirport(airportRepository.findAirportByName(flight.getDeparture()));
            entity.get().setDestinationAirport(airportRepository.findAirportByName(flight.getDestination()));
            flightRepository.save(entity.get());
        }
    }

    public void deleteFlight(Long id) {
        if (!flightRepository.existsById(id)) {
            throw new ApplicationException("Flight does not exist.");
        }
        flightRepository.deleteById(id);
    }

    public String getCatFact() throws ApplicationException {
        Optional<CatFactDto> response = Optional.ofNullable(restTemplate
                .getForObject("https://catfact.ninja/fact?max_length=140", CatFactDto.class));
        if (response.isEmpty()) {
            throw new ApplicationException("API error.");
        }
        return response.get().getFact();
    }

    public int getNumberOfFlights() {
        return flightRepository.countRows();
    }

    public void bookTicket(Long id) {
        if (!ticketRepository.existsById(id)) {
            throw new ApplicationException("The ticket does not exist.");
        }
        Optional<Ticket> ticket = ticketRepository.findById(id);
        if (ticket.isPresent() && !ticket.get().isBooked()) {
            ticket.get().setBooked(true);
            ticketRepository.save(ticket.get());
        } else {
            throw new ApplicationException("The ticket is already booked.");
        }
    }
}
