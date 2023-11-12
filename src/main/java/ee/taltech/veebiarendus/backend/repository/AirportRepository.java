package ee.taltech.veebiarendus.backend.repository;

import ee.taltech.veebiarendus.backend.entity.Airport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AirportRepository extends JpaRepository<Airport, Long> {

    @Query("SELECT a FROM Airport a WHERE a.id = ?1")
    List<Airport> findAirportById(Long id);

    @Query("SELECT a FROM Airport a WHERE a.name =?1")
    Airport findAirportByName(String name);
}
