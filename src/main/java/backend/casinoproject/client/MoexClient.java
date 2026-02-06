package backend.casinoproject.client;

import backend.casinoproject.models.Candles;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Component
public class MoexClient {
    public JsonNode loadCandles(String ticker) throws JsonProcessingException {
        RestTemplate restTemplate = new RestTemplate();
        String url =
                "https://iss.moex.com/iss/engines/stock/markets/shares/boards/TQBR/securities/"
                        + ticker + "/candles.json?interval=60&from=2024-01-01";
        String response = restTemplate.getForObject(url, String.class);
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(response);
        return root.path("candles").path("data");
    }

}
