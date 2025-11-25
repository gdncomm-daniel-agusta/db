package bootcamp.db.kafka;

import bootcamp.db.model.KafkaMessage;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {
  private static final String TOPIC_NAME = "1.qa.kafka.bootcamp";

  private final KafkaTemplate<String, String> kafkaTemplate;

  private final ObjectMapper objectMapper = new ObjectMapper();

  public KafkaProducerService(KafkaTemplate<String, String> kafkaTemplate) {
    this.kafkaTemplate = kafkaTemplate;
  }

  public void publish(KafkaMessage kafkaMessage) throws JsonProcessingException {
    kafkaTemplate.send(TOPIC_NAME, objectMapper.writeValueAsString(kafkaMessage));
  }

}
