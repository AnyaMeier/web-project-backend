package ee.taltech.veebiarendus.backend.repository;

import ee.taltech.veebiarendus.backend.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface TicketRepository  extends JpaRepository<Ticket, Long> {

    @Query("SELECT t FROM Ticket t WHERE t.departure = ?1")
    List<Ticket> findTicketByDeparture(String departure);

    @Query("SELECT t FROM Ticket t WHERE t.destination = ?1")
    List<Ticket> findTicketByDestination(String destination);
}
