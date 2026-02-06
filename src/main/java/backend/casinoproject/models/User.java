package backend.casinoproject.models;

import jakarta.persistence.*;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name="users")
public class User {
    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @Column(name="username",
            nullable = false)
    private String username;

    @Column(name="email",
            nullable = false)
    private String email;

    @Column(name="role",
    nullable = false)
    private String role;

    @Column(name="created_at")
    private LocalDateTime createdAt;

    @ManyToMany
    @JoinTable(
            name = "users_stocks",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "stock_id")
    )
    private Set<Stocks> activeStocks = new HashSet<Stocks>();

    public User() {
    }


    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Set<Stocks> getActiveStocks() {
        return activeStocks;
    }

    public void setActiveStocks(Set<Stocks> activeStocks) {
        this.activeStocks = activeStocks;
    }

    public String getRole() {
        return role;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setCreatedAt(LocalDateTime created_at) {
        this.createdAt = created_at;
    }

    public void addStock(Stocks stock) {
        activeStocks.add(stock);
        stock.getUsers().add(this);
    }

    public void removeStock(Stocks stock) {
        activeStocks.remove(stock);
        stock.getUsers().remove(this);
    }

    public User(UUID id, String username, String email, String role, LocalDateTime createdAt, Set<Stocks> activeStocks) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.role = role;
        this.createdAt = createdAt;
        this.activeStocks = activeStocks;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User)) return false;
        User user = (User) o;
        return id != null && id.equals(user.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}
