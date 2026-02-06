package backend.casinoproject.utils;

import backend.casinoproject.models.Candles;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.util.List;

public class util {
//    public List<Candles> parse(String response) throws JsonProcessingException {
//        ObjectMapper mapper = new ObjectMapper();
//        JsonNode root = mapper.readTree(response);
//        JsonNode candles = root.path("candles").path("data");
//
//        for (JsonNode candle : candles) {
//            String ts = candle.get(6).asText();
//            BigDecimal open = candle.get(0).decimalValue();
//            BigDecimal close = candle.get(1).decimalValue();
//            BigDecimal high = candle.get(2).decimalValue();
//            BigDecimal low = candle.get(3).decimalValue();
//            long volume = candle.get(5).asLong();
//        }
//
//        return null;
//
//    }
}
