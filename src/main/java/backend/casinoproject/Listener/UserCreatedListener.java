package backend.casinoproject.Listener;

import backend.casinoproject.DTO.UserCreatedEvent;
import backend.casinoproject.models.User;
import backend.casinoproject.repositories.AppUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserCreatedListener {
    private final AppUserRepository appUserRepository;

    @Autowired
    public UserCreatedListener(AppUserRepository appUserRepository) {
        this.appUserRepository = appUserRepository;
    }

    @KafkaListener(
            topics = "user.created",
            groupId = "business-service",
            containerFactory = "kafkaListenerContainerFactory"
    )
    @Transactional
    public void handle(UserCreatedEvent event) {

        if (appUserRepository.existsById(event.userId())) {
            return; // идемпотентность
        }

        User user = new User();
        user.setId(event.userId());
        user.setUsername(event.username());
        user.setEmail(event.email());
        user.setRole(event.role());
        user.setCreatedAt(event.createdAt());

        appUserRepository.save(user);
    }
}
