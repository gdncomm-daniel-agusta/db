package bootcamp.db.controller;

import bootcamp.db.kafka.KafkaProducerService;
import bootcamp.db.model.KafkaMessage;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/kafka")
public class KafkaController {

  private final KafkaProducerService kafkaProducerService;

  public KafkaController(KafkaProducerService kafkaProducerService) {
    this.kafkaProducerService = kafkaProducerService;
  }

  @PostMapping
  public ResponseEntity<Void> upsert(@RequestBody KafkaMessage kafkaMessage) throws JsonProcessingException {
    kafkaProducerService.publish(kafkaMessage);
    return ResponseEntity.noContent().<Void>build();
  }

}
