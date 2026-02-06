package backend.casinoproject.controllers;

import backend.casinoproject.models.CandleId;
import backend.casinoproject.models.Candles;
import backend.casinoproject.models.Stocks;
import backend.casinoproject.services.CandleService;
import backend.casinoproject.services.StocksService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class forParsingController {

    private StocksService stocksService;
    private CandleService candleServices;

    @Autowired
    public forParsingController(StocksService stocksService, CandleService candleServices) {
        this.stocksService = stocksService;
        this.candleServices = candleServices;
    }

    @GetMapping("/test")
    public void test() throws JsonProcessingException {
        candleServices.syncCandles();
    }
}

