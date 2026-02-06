package backend.casinoproject.repositories;

import backend.casinoproject.models.Candles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CandlesRepository extends JpaRepository<Candles, Integer> {
}
