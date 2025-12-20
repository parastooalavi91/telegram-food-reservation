package com.parastoo.foodbot.config;

import com.parastoo.foodbot.model.Food;
import com.parastoo.foodbot.repository.FoodRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class FoodDataInitializer implements CommandLineRunner {

    private final FoodRepository foodRepository;

    public FoodDataInitializer(FoodRepository foodRepository) {
        this.foodRepository = foodRepository;
    }

    @Override
    public void run(String... args) {
        if (foodRepository.count() == 0) {
            foodRepository.save(new Food("Kebab", "KB"));
            foodRepository.save(new Food("Pizza", "PZ"));
            foodRepository.save(new Food("Salad", "SL"));
        }
    }
}
