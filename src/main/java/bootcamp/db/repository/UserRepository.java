package bootcamp.db.repository;

import bootcamp.db.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {

  //TODO create find by username
  Optional<User> ;

  //TODO create find by email use native query
  Optional<User> ;
}