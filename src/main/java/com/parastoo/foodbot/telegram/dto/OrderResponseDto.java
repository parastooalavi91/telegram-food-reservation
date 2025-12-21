package com.parastoo.foodbot.telegram.dto;

import com.parastoo.foodbot.enums.OrderStatus;

import java.time.LocalDateTime;

public class OrderResponseDto {

    private Long orderId;
    private Long telegramUserId;
    private String foodCode;
    private String foodName;
    private OrderStatus status;
    private LocalDateTime createdAt;

    public OrderResponseDto() {}

    public OrderResponseDto(Long orderId, Long telegramUserId, String foodCode, String foodName,
                            OrderStatus status, LocalDateTime createdAt) {
        this.orderId = orderId;
        this.telegramUserId = telegramUserId;
        this.foodCode = foodCode;
        this.foodName = foodName;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }

    public Long getTelegramUserId() { return telegramUserId; }
    public void setTelegramUserId(Long telegramUserId) { this.telegramUserId = telegramUserId; }

    public String getFoodCode() { return foodCode; }
    public void setFoodCode(String foodCode) { this.foodCode = foodCode; }

    public String getFoodName() { return foodName; }
    public void setFoodName(String foodName) { this.foodName = foodName; }

    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
