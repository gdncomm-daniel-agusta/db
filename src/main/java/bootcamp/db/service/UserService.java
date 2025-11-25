package bootcamp.db.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import bootcamp.db.entity.User;

public interface UserService {

  List<User> findAll();

  Optional<User> findById(UUID id);

  User upsert(User user);

  void delete(UUID id);

  Optional<User> findByUsername(String username);

  Optional<User> findByEmail(String email);
}
