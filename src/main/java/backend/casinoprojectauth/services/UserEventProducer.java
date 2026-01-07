package backend.casinoprojectauth.services;

import backend.casinoprojectauth.DTO.UserCreatedEvent;
import backend.casinoprojectauth.models.User;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class UserEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public UserEventProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendUserCreated(User user) {
        UserCreatedEvent event = new UserCreatedEvent(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getRole(),
                user.getCreatedAt()
        );

        kafkaTemplate.send("user.created", user.getId().toString(), event)
                .whenComplete((res, ex) -> {
                    if (ex != null) {
                        System.err.println("Kafka ERROR");
                        ex.printStackTrace();
                    } else {
                        System.out.println("Kafka OK");
                    }
                });

    }
}

