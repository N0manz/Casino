package backend.casinoproject.controllers;

import backend.casinoproject.models.User;
import backend.casinoproject.models.UserPrincipal;
import backend.casinoproject.services.AppUserService;
import backend.casinoproject.services.StocksService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final AppUserService userService;
    private final StocksService stocksService;

    @Autowired
    public UserController(AppUserService userService, StocksService stocksService) {
        this.userService = userService;
        this.stocksService = stocksService;
    }

//    @GetMapping("/jwttest")
//    public User check(Authentication authentication){
//        Jwt jwt = (Jwt) authentication.getPrincipal();
//        UUID id = UUID.fromString(j)
//        System.out.println(id);
//        return userService.findOneUser(id);
//    }

    @PostMapping("/add/{stockId}")
    public void addStock(
            @PathVariable int stockId,
            Authentication authentication
    ) {
        UserPrincipal user = (UserPrincipal) authentication.getPrincipal();
        userService.addStockToList(user.getId(), stockId);
    }

    @DeleteMapping("/remove/{stockId}")
    public void removeStock(
            @PathVariable int stockId,
            Authentication authentication
    ){
        UserPrincipal user = (UserPrincipal) authentication.getPrincipal();
        userService.removeStockFromList(user.getId(), stockId);
    }

}
