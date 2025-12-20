package com.parastoo.foodbot.service;

import com.parastoo.foodbot.enums.OrderStatus;
import com.parastoo.foodbot.model.Food;
import com.parastoo.foodbot.model.FoodOrder;
import com.parastoo.foodbot.model.TelegramUser;
import com.parastoo.foodbot.repository.FoodOrderRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class FoodOrderService {

    private final FoodOrderRepository foodOrderRepository;

    public FoodOrderService(FoodOrderRepository foodOrderRepository) {
        this.foodOrderRepository = foodOrderRepository;
    }

    @Transactional
    public FoodOrder createOrder(TelegramUser user, Food food, int quantity) {
        if (user == null) throw new IllegalArgumentException("User is required");
        if (food == null) throw new IllegalArgumentException("Food is required");
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be > 0");

        FoodOrder order = new FoodOrder();
        order.setUser(user);
        order.setFood(food);
        order.setQuantity(quantity);
        order.setStatus(OrderStatus.CREATED);

        return foodOrderRepository.save(order);
    }

    @Transactional
    public FoodOrder confirm(FoodOrder order) {
        order.setStatus(OrderStatus.CONFIRMED);
        return foodOrderRepository.save(order);
    }

    @Transactional
    public FoodOrder cancel(FoodOrder order) {
        order.setStatus(OrderStatus.CANCELLED);
        return foodOrderRepository.save(order);
    }
}
