package backend.casinoproject.services;

import backend.casinoproject.client.MoexClient;
import backend.casinoproject.models.CandleId;
import backend.casinoproject.models.Candles;
import backend.casinoproject.models.Stocks;
import backend.casinoproject.repositories.CandlesRepository;
import backend.casinoproject.repositories.StocksRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class CandleService {

    private CandlesRepository candlesRepository;
    private StocksRepository stocksRepository;
    private StocksService stocksService;
    private MoexClient moexClient;
    @Autowired
    public CandleService(CandlesRepository candlesRepository, StocksRepository stocksRepository, StocksService stocksService, MoexClient moexClient) {
        this.candlesRepository = candlesRepository;
        this.stocksRepository = stocksRepository;
        this.stocksService = stocksService;
        this.moexClient = moexClient;
    }
    @Transactional
    public void saveForCurrentTicker(List<Candles> candles) {
        candlesRepository.saveAll(candles);
    }

    @Transactional
    public void syncCandles() throws JsonProcessingException {
        for(Stocks stock: stocksService.findAll()){
            List<Candles> candlesList = new ArrayList<>();
            JsonNode candles = moexClient.loadCandles(stock.getTicker());
            for (JsonNode candle : candles) {
                Candles candleObj = new Candles();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                LocalDateTime ts = LocalDateTime.parse(
                        candle.get(6).asText(),
                        formatter
                );

                candleObj.setId( new CandleId(
                        stock.getId(),
                        ts,
                        60)
                );
                candleObj.setStock(stock);
                candleObj.setOpen(candle.get(0).decimalValue()); // open
                candleObj.setClose(candle.get(1).decimalValue()); // close
                candleObj.setHigh(candle.get(2).decimalValue()); // high
                candleObj.setLow(candle.get(3).decimalValue()); // low
                candleObj.setVolume(candle.get(5).asLong()); // volume
                candlesList.add(candleObj);
            }
            saveForCurrentTicker(candlesList);
        }
    }

}
