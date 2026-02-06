package backend.casinoproject.models;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;

@Embeddable
public class CandleId implements Serializable {

    private Integer stockId;
    private LocalDateTime ts;
    private Integer tf;

    public CandleId(Integer stockId, LocalDateTime ts, Integer tf) {
        this.stockId = stockId;
        this.ts = ts;
        this.tf = tf;
    }

    public CandleId() {
    }

    public Integer getStockId() {
        return stockId;
    }

    public void setStockId(Integer stockId) {
        this.stockId = stockId;
    }

    public LocalDateTime getTs() {
        return ts;
    }

    public void setTs(LocalDateTime ts) {
        this.ts = ts;
    }

    public Integer getTf() {
        return tf;
    }

    public void setTf(Integer tf) {
        this.tf = tf;
    }
}
