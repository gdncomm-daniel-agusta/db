package bootcamp.db.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import bootcamp.db.cache.CacheService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bootcamp.db.entity.User;
import bootcamp.db.repository.UserRepository;

@Service
@Transactional
public class UserServiceImpl implements UserService {

  private final UserRepository userRepository;

  private final CacheService cacheService;

  public UserServiceImpl(UserRepository userRepository, CacheService cacheService) {
    this.userRepository = userRepository;
    this.cacheService = cacheService;
  }

  @Override
  public List<User> findAll() {
	//TODO return find all from repository
    return ;
  }

  @Override
  public Optional<User> findById(UUID id) {
    return userRepository.findById(id);
  }

  @Override
  public User upsert(User user) {
	//TODO store user and return result
    return ;
  }

  @Override
  public void delete(UUID id) {
	//TODO delete by id
    
  }

  @Override
  public Optional<User> findByUsername(String username) {
	//TODO find by username
    return ;
  }

  @Override
  public Optional<User> findByEmail(String email) {
	//TODO find by email
    return ;
  }
}
