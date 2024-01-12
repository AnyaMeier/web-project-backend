package ee.taltech.veebiarendus.backend.repository;

import ee.taltech.veebiarendus.backend.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findBookingsByUsername(String username);
}
