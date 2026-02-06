package backend.casinoproject.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name="stocks")
public class Stocks {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name="ticker",
    nullable = false,
    length = 30)
    private String ticker;

    @Column(name="name",
        nullable=false,
        length = 30)
    private String name;

    @Column(name="board")
    private String board;

    @Column(name="stock_description")
    private String description;

    @OneToMany(mappedBy = "stock", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Candles> candles = new ArrayList<>();

    @ManyToMany(mappedBy = "activeStocks")
    private Set<User> users = new HashSet<>();

    public Set<User> getUsers() {
        return users;
    }

    public void setUsers(Set<User> users) {
        this.users = users;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTicker() {
        return ticker;
    }

    public void setTicker(String ticker) {
        this.ticker = ticker;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBoard() {
        return board;
    }

    public void setBoard(String board) {
        this.board = board;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<Candles> getCandles() {
        return candles;
    }

    public void setCandles(List<Candles> candles) {
        this.candles = candles;
    }

    public void addUser(User user) {
        users.add(user);
        user.getActiveStocks().add(this);
    }

    public void removeUser(User user) {
        users.remove(user);
        user.getActiveStocks().remove(this);
    }

    public Stocks() {
    }

    public Stocks(int id, String ticker, String name, String board, String description, List<Candles> candles) {
        this.id = id;
        this.ticker = ticker;
        this.name = name;
        this.board = board;
        this.description = description;
        this.candles = candles;
    }

    @Override
    public String toString() {
        return "Stocks{" +
                "id=" + id +
                ", ticker='" + ticker + '\'' +
                ", name='" + name + '\'' +
                ", board='" + board + '\'' +
                ", description='" + description + '\'' +
                ", candles=" + candles +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Stocks)) return false;
        Stocks stocks = (Stocks) o;
        return id != 0 && id == stocks.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}
