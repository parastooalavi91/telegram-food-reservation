package com.parastoo.foodbot.service;

import com.parastoo.foodbot.enums.OrderStatus;
import com.parastoo.foodbot.model.FoodOrder;
import com.parastoo.foodbot.repository.FoodOrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AdminOrderManagementService {

    private final FoodOrderRepository foodOrderRepository;

    public AdminOrderManagementService(FoodOrderRepository foodOrderRepository) {
        this.foodOrderRepository = foodOrderRepository;
    }

    @Transactional
    public FoodOrder updateStatus(Long orderId, OrderStatus status) {
        if (orderId == null) {
            throw new IllegalArgumentException("orderId is required");
        }
        if (status == null) {
            throw new IllegalArgumentException("status is required");
        }

        FoodOrder order = foodOrderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + orderId));

        order.setStatus(status);
        return foodOrderRepository.save(order);
    }
}
