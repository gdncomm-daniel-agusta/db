package bootcamp.db.controller;

import bootcamp.db.entity.User;
import bootcamp.db.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/users")
public class UserController {

  private final UserService userService;

  public UserController(UserService userService) {
    this.userService = userService;
  }

  @GetMapping
  public List<User> list() {
    return userService.findAll();
  }

  @GetMapping("/{id}")
  public ResponseEntity<User> get(@PathVariable UUID id) {
    return userService.findById(id)
        .map(ResponseEntity::ok)
        .orElseGet(() -> ResponseEntity.notFound().build());
  }

  @PostMapping
  public ResponseEntity<User> upsert(@RequestBody User user) {
    User saved = userService.upsert(user);
    return ResponseEntity.ok(saved);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    return userService.findById(id)
        .map(existing -> {
          userService.delete(id);
          return ResponseEntity.noContent().<Void>build();
        })
        .orElseGet(() -> ResponseEntity.notFound().build());
  }

  @GetMapping("/by-username")
  public ResponseEntity<User> findByUsername(@RequestParam("username") String username) {
    return userService.findByUsername(username)
        .map(ResponseEntity::ok)
        .orElseGet(() -> ResponseEntity.notFound().build());
  }

  @GetMapping("/by-email")
  public ResponseEntity<User> findByEmail(@RequestParam("email") String email) {
    return userService.findByEmail(email)
        .map(ResponseEntity::ok)
        .orElseGet(() -> ResponseEntity.notFound().build());
  }
}
