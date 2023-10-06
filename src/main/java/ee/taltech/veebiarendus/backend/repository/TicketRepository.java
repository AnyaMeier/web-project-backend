package ee.taltech.veebiarendus.backend.repository;

import ee.taltech.veebiarendus.backend.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository  extends JpaRepository<Ticket, Long> {
}
