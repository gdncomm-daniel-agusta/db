package bootcamp.db.kafka;

import bootcamp.db.model.KafkaMessage;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaListenerService {
  private static final String TOPIC_NAME = "1.qa.kafka.bootcamp";

  private final ObjectMapper objectMapper = new ObjectMapper();

  @KafkaListener(topics = TOPIC_NAME)
  public void listen(String message) {
    try {
      KafkaMessage kafkaMessage = objectMapper.readValue(message, KafkaMessage.class);
      System.out.println("[KAFKA] " + kafkaMessage.getUsername() + " : " + kafkaMessage.getMessage());
    } catch (Exception e) {
      System.out.println("error convert : " + message);
    }
  }
}
