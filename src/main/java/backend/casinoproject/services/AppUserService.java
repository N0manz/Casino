package backend.casinoproject.services;

import backend.casinoproject.models.Stocks;
import backend.casinoproject.models.User;
import backend.casinoproject.repositories.AppUserRepository;
import backend.casinoproject.repositories.StocksRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
public class AppUserService {

    private final AppUserRepository appUserRepository;
    private final StocksRepository stocksRepository;

    @Autowired
    public AppUserService(AppUserRepository appUserRepository, StocksRepository stocksRepository) {
        this.appUserRepository = appUserRepository;
        this.stocksRepository = stocksRepository;
    }

    public User findOneUser(UUID id) {
        Optional<User> user = appUserRepository.findById(id);
        return user.orElse(null);
    }


    @Transactional
    public void addStockToList(UUID userId, int stockId) {
        User user = appUserRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Stocks stock = stocksRepository.findById(stockId)
                .orElseThrow(() -> new RuntimeException("Stock not found"));

        user.addStock(stock);
    }

    @Transactional
    public void removeStockFromList(UUID userId, int stockId){

        User user = appUserRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Stocks stock = stocksRepository.findById(stockId)
                .orElseThrow(() -> new RuntimeException("Stock not found"));

        user.removeStock(stock);
    }

    public User findByUsername(String username) {
        Optional<User> user = appUserRepository.findByUsername(username);
        return user.orElse(null);
    }

}
