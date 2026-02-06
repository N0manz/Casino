package backend.casinoproject.repositories;

import backend.casinoproject.models.Candles;
import backend.casinoproject.models.Stocks;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StocksRepository extends JpaRepository<Stocks, Integer> {
    public Stocks findByTicker(String ticker);
    public List<Stocks> findAllByOrderByTickerAsc();
    public Optional<Stocks> findById(int id);
    public List<Candles> findCandlesById(int id);

}
