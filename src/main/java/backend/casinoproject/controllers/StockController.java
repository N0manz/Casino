package backend.casinoproject.controllers;

import backend.casinoproject.models.Stocks;
import backend.casinoproject.services.StocksService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/stocks")
public class StockController {
    private final StocksService stocksService;

    @Autowired
    public StockController(StocksService stocksService) {
        this.stocksService = stocksService;
    }

    @GetMapping("/all")
    public List<Stocks> getAllStocks() {
        return stocksService.findAll();
    }

    @GetMapping("/{id}")
    public Stocks getStockById(@PathVariable int id) {
        return stocksService.findById(id);
    }

}
