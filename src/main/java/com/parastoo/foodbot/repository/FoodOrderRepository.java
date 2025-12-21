package com.parastoo.foodbot.repository;

import com.parastoo.foodbot.model.FoodOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.time.LocalDateTime;
import java.util.List;

public interface FoodOrderRepository
        extends JpaRepository<FoodOrder, Long> {
    List<FoodOrder> findAllByUser_TelegramUserId(Long telegramUserId);

    List<FoodOrder> findAllByCreatedAtBetween(LocalDateTime from, LocalDateTime to);

    List<FoodOrder> findAllByUser_TelegramUserIdAndCreatedAtBetween(
            Long telegramUserId,
            LocalDateTime from,
            LocalDateTime to
    );
}

