package backend.casinoprojectauth.DTO;

import java.time.LocalDateTime;
import java.util.UUID;

public record UserCreatedEvent(
        UUID userId,
        String username,
        String email,
        String role,
        LocalDateTime createdAt
) {}
