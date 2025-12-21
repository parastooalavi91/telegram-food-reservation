package com.parastoo.foodbot.model;

import com.parastoo.foodbot.enums.UserState;
import jakarta.persistence.*;

@Entity
@Table(
        name = "telegram_users",
        uniqueConstraints = @UniqueConstraint(columnNames = "telegram_user_id")
)
public class TelegramUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "telegram_user_id", nullable = false)
    private Long telegramUserId;

    private String username;

    @Column(name = "first_name")
    private String firstName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserState state = UserState.IDLE;

    // برای state machine
    @Column(name = "pending_food_id")
    private Long pendingFoodId;

    @Column(name = "pending_quantity")
    private Integer pendingQuantity;

    private Long pendingOrderId;

    public Long getId() {
        return id;
    }

    public Long getTelegramUserId() {
        return telegramUserId;
    }

    public void setTelegramUserId(Long telegramUserId) {
        this.telegramUserId = telegramUserId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public UserState getState() {
        return state;
    }

    public void setState(UserState state) {
        this.state = state;
    }

    public Long getPendingFoodId() {
        return pendingFoodId;
    }

    public void setPendingFoodId(Long pendingFoodId) {
        this.pendingFoodId = pendingFoodId;
    }

    public Integer getPendingQuantity() {
        return pendingQuantity;
    }

    public void setPendingQuantity(Integer pendingQuantity) {
        this.pendingQuantity = pendingQuantity;
    }

    public Long getPendingOrderId() {
        return pendingOrderId;
    }

    public void setPendingOrderId(Long pendingOrderId) {
        this.pendingOrderId = pendingOrderId;
    }
}
