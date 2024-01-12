package ee.taltech.veebiarendus.backend.repository;

import ee.taltech.veebiarendus.backend.entity.Flight;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface FlightRepository extends JpaRepository<Flight, Long> {


    @Query("SELECT t FROM Flight t WHERE t.departureAirport.id = ?1")
    List<Flight> findFlightByDeparture(Long departure);

    @Query("SELECT t FROM Flight t WHERE t.destinationAirport.id = ?1")
    List<Flight> findFlightByDestination(Long destination);

    @Query("SELECT COUNT(t) FROM Flight t")
    int countRows();
    @Query("SELECT f FROM Flight f WHERE " +
            "LOWER(f.departureAirport.name) LIKE LOWER(CONCAT('%',?1,'%')) OR " +
            "LOWER(f.destinationAirport.name) LIKE LOWER(CONCAT('%',?1,'%')) OR " +
            "LOWER(f.company) LIKE LOWER(CONCAT('%',?1,'%'))")
    Page<Flight> findBySearchQuery(String query, Pageable pageable);
}



