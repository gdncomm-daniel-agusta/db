package bootcamp.db.repository;

import bootcamp.db.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {

  Optional<User> findByUsername(String username);

  @Query(value = "SELECT * FROM users u WHERE u.email = ?1", nativeQuery = true)
  Optional<User> findByEmail(String email);
}