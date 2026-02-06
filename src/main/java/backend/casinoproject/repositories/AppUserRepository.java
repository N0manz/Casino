package backend.casinoproject.repositories;

import backend.casinoproject.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface AppUserRepository extends JpaRepository<User, UUID> {
    public Optional<User> findById(UUID id);
    public boolean existsById(UUID id);
    public Optional<User> findByUsername(String username);

}
