package ee.taltech.veebiarendus.backend.repository;

import ee.taltech.veebiarendus.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface UserRepository extends JpaRepository<User, Long> {

    @Query("SELECT u FROM User u WHERE u.username = ?1")
    User findUserByName(String username);

    boolean existsByUsername(String username);
}
