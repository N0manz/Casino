package backend.casinoproject.services;

import backend.casinoproject.models.Candles;
import backend.casinoproject.models.Stocks;
import backend.casinoproject.repositories.StocksRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class StocksService {
    private final StocksRepository stocksRepository;

    @Autowired
    public StocksService(StocksRepository stocksRepository) {
        this.stocksRepository = stocksRepository;
    }

    public List<Stocks> findAll() {
        return stocksRepository.findAll();
    }

    public Stocks findOneStock(String ticker) {
        return stocksRepository.findByTicker(ticker);
    }

    public void save(Stocks stocks) {stocksRepository.save(stocks);}

    public Stocks findById(int id) {
        Optional<Stocks> stocks = stocksRepository.findById(id);
        return stocks.orElse(null);
    }

    public List<Candles> showCandles(int id) {
        return stocksRepository.findCandlesById(id);
    }
}
