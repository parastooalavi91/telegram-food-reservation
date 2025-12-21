package com.parastoo.foodbot.telegram.dto;

import com.parastoo.foodbot.enums.OrderStatus;

public class UpdateOrderStatusRequestDto {
    private OrderStatus status;

    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
}
