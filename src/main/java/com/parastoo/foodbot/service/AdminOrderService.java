package com.parastoo.foodbot.service;

import com.parastoo.foodbot.telegram.dto.OrderResponseDto;
import org.springframework.stereotype.Service;
import com.parastoo.foodbot.model.FoodOrder;
import com.parastoo.foodbot.repository.FoodOrderRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AdminOrderService {

    private final FoodOrderRepository foodOrderRepository;

    public AdminOrderService(FoodOrderRepository foodOrderRepository) {
        this.foodOrderRepository = foodOrderRepository;
    }

    public List<OrderResponseDto> getOrders(Long telegramUserId, LocalDateTime from, LocalDateTime to) {

        List<FoodOrder> orders;

        boolean hasUserFilter = telegramUserId != null;
        boolean hasTimeFilter = from != null && to != null;

        if (hasUserFilter && hasTimeFilter) {
            orders = foodOrderRepository.findAllByUser_TelegramUserIdAndCreatedAtBetween(telegramUserId, from, to);
        } else if (hasUserFilter) {
            orders = foodOrderRepository.findAllByUser_TelegramUserId(telegramUserId);
        } else if (hasTimeFilter) {
            orders = foodOrderRepository.findAllByCreatedAtBetween(from, to);
        } else {
            orders = foodOrderRepository.findAll();
        }

        return orders.stream().map(this::toDto).toList();
    }

    private OrderResponseDto toDto(FoodOrder order) {
        return new OrderResponseDto(
                order.getId(),
                order.getUser().getTelegramUserId(),
                order.getFood().getCode(),
                order.getFood().getName(),
                order.getStatus(),
                order.getCreatedAt()
        );
    }
}