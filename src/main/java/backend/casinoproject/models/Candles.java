package backend.casinoproject.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name="candles")
public class Candles {

    @EmbeddedId
    private CandleId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("stockId")
    @JoinColumn(name="stock_id", nullable=false)
    private Stocks stock;


    @Column(name="open",
    precision = 12,
    scale = 6,
    nullable = false)
    private BigDecimal open;

    @Column(name="high",
            precision = 12,
            scale = 6,
            nullable = false)
    private BigDecimal high;

    @Column(name="low",
            precision = 12,
            scale = 6,
            nullable = false)
    private BigDecimal low;

    @Column(name="close",
            precision = 12,
            scale = 6,
            nullable = false)
    private BigDecimal close;

    @Column(name="volume")
    private Long volume;

    public CandleId getId() {
        return id;
    }

    public Stocks getStock() {
        return stock;
    }

    public BigDecimal getOpen() {
        return open;
    }

    public BigDecimal getHigh() {
        return high;
    }

    public BigDecimal getLow() {
        return low;
    }

    public BigDecimal getClose() {
        return close;
    }

    public Long getVolume() {
        return volume;
    }

    public void setId(CandleId id) {
        this.id = id;
    }

    public void setStock(Stocks stock) {
        this.stock = stock;
    }

    public void setOpen(BigDecimal open) {
        this.open = open;
    }

    public void setHigh(BigDecimal high) {
        this.high = high;
    }

    public void setLow(BigDecimal low) {
        this.low = low;
    }

    public void setClose(BigDecimal close) {
        this.close = close;
    }

    public void setVolume(Long volume) {
        this.volume = volume;
    }

    public Candles() {

    }

    public Candles(CandleId id, Stocks stock, BigDecimal open, BigDecimal high, BigDecimal low, BigDecimal close, Long volume) {
        this.id = id;
        this.stock = stock;
        this.open = open;
        this.high = high;
        this.low = low;
        this.close = close;
        this.volume = volume;
    }

    @Override
    public String toString() {
        return "Candles{" +
                "id=" + id +
                ", open=" + open +
                ", high=" + high +
                ", low=" + low +
                ", close=" + close +
                ", volume=" + volume +
                '}';
    }
}
