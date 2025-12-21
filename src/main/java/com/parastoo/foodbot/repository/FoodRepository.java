package com.parastoo.foodbot.repository;

import com.parastoo.foodbot.model.Food;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FoodRepository extends JpaRepository<Food, Long> {
    Optional<Food> findByCode(String code);
    List<Food> findByActiveTrue();
    boolean existsByCode(String code);
}
