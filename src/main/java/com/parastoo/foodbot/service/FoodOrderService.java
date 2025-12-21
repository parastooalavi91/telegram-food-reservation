package com.parastoo.foodbot.service;

import com.parastoo.foodbot.enums.OrderStatus;
import com.parastoo.foodbot.model.Food;
import com.parastoo.foodbot.model.FoodOrder;
import com.parastoo.foodbot.model.TelegramUser;
import com.parastoo.foodbot.repository.FoodOrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class FoodOrderService {

    private final FoodOrderRepository foodOrderRepository;
    private final TelegramUserService telegramUserService;
    private final FoodService foodService;

    public FoodOrderService(FoodOrderRepository foodOrderRepository,
                            TelegramUserService telegramUserService,
                            FoodService foodService) {
        this.foodOrderRepository = foodOrderRepository;
        this.telegramUserService = telegramUserService;
        this.foodService = foodService;
    }

    @Transactional
    public FoodOrder createOrder(Long telegramUserId, String foodCode) {
        if (telegramUserId == null) {
            throw new IllegalArgumentException("telegramUserId is required");
        }
        if (foodCode == null || foodCode.isBlank()) {
            throw new IllegalArgumentException("foodCode is required");
        }

        TelegramUser user = telegramUserService.getOrCreateUser(telegramUserId);
        Food food = foodService.getByCodeOrThrow(foodCode);

        FoodOrder order = new FoodOrder();
        order.setUser(user);
        order.setFood(food);
        order.setStatus(OrderStatus.CREATED);
        order.setCreatedAt(LocalDateTime.now());

        return foodOrderRepository.save(order);
    }

    @Transactional(readOnly = true)
    public List<FoodOrder> getOrders(Long telegramUserId, LocalDateTime from, LocalDateTime to) {
        boolean hasUserFilter = telegramUserId != null;
        boolean hasTimeFilter = from != null && to != null;

        if (hasUserFilter && hasTimeFilter) {
            return foodOrderRepository.findAllByUser_TelegramUserIdAndCreatedAtBetween(telegramUserId, from, to);
        } else if (hasUserFilter) {
            return foodOrderRepository.findAllByUser_TelegramUserId(telegramUserId);
        } else if (hasTimeFilter) {
            return foodOrderRepository.findAllByCreatedAtBetween(from, to);
        } else {
            return foodOrderRepository.findAll();
        }
    }

    @Transactional(readOnly = true)
    public List<FoodOrder> getUserOrders(Long telegramUserId) {
        if (telegramUserId == null) {
            throw new IllegalArgumentException("telegramUserId is required");
        }
        return foodOrderRepository.findAllByUser_TelegramUserId(telegramUserId);
    }

    @Transactional
    public FoodOrder updateStatus(Long orderId, OrderStatus status) {
        FoodOrder order = foodOrderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + orderId));

        order.setStatus(status);
        return foodOrderRepository.save(order);
    }

    @Transactional
    public FoodOrder confirmOrder(FoodOrder order) {
        if (order == null) {
            throw new IllegalArgumentException("Order is null");
        }

        if (order.getStatus() != OrderStatus.CREATED) {
            throw new IllegalStateException(
                    "Only CREATED orders can be confirmed. Current status: " + order.getStatus()
            );
        }

        order.setStatus(OrderStatus.CONFIRMED);
        return foodOrderRepository.save(order);
    }

    @Transactional
    public void cancelOrder(FoodOrder order) {
        if (order == null) {
            throw new IllegalArgumentException("Order is null");
        }

        if (order.getStatus() == OrderStatus.CONFIRMED) {
            throw new IllegalStateException("Confirmed orders cannot be cancelled");
        }

        order.setStatus(OrderStatus.CANCELLED);
        foodOrderRepository.save(order);
    }

    @Transactional(readOnly = true)
    public FoodOrder getByIdOrThrow(Long orderId) {
        if (orderId == null) {
            throw new IllegalArgumentException("Order id is required");
        }

        return foodOrderRepository.findById(orderId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Order not found: " + orderId)
                );
    }
}