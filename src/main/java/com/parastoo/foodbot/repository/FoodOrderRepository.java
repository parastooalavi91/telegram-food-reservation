package com.parastoo.foodbot.repository;

import com.parastoo.foodbot.model.FoodOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface FoodOrderRepository
        extends JpaRepository<FoodOrder, Long>, JpaSpecificationExecutor<FoodOrder> {
}

