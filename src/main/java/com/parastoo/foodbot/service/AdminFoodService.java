package com.parastoo.foodbot.service;

import com.parastoo.foodbot.telegram.dto.CreateFoodRequestDto;
import com.parastoo.foodbot.model.Food;
import com.parastoo.foodbot.repository.FoodRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AdminFoodService {

    private final FoodRepository foodRepository;

    public AdminFoodService(FoodRepository foodRepository) {
        this.foodRepository = foodRepository;
    }

    @Transactional
    public Food createFood(CreateFoodRequestDto req) {
        if (req == null) {
            throw new IllegalArgumentException("Request is null");
        }
        if (req.getCode() == null || req.getCode().isBlank()) {
            throw new IllegalArgumentException("Food code is required");
        }
        if (req.getName() == null || req.getName().isBlank()) {
            throw new IllegalArgumentException("Food name is required");
        }

        String code = req.getCode().trim();
        String name = req.getName().trim();

        if (foodRepository.existsByCode(code)) {
            throw new IllegalArgumentException("Food code already exists: " + code);
        }

        Food food = new Food();
        food.setCode(code);
        food.setName(name);
        food.setActive(req.getActive() == null ? true : req.getActive());

        return foodRepository.save(food);
    }

    @Transactional
    public Food toggleActive(Long id, boolean active) {
        Food food = foodRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Food not found: " + id));

        food.setActive(active);
        return foodRepository.save(food);
    }
}
