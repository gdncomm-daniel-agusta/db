package bootcamp.db.model;

public class KafkaMessage {
  private String username;
  private String message;

  public KafkaMessage() {}

  public KafkaMessage(String username, String message) {
    this.username = username;
    this.message = message;
  }

  public String getUsername() {
    return username;
  }

  public void setUsername(String username) {
    this.username = username;
  }

  public String getMessage() {
    return message;
  }

  public void setMessage(String message) {
    this.message = message;
  }
}
