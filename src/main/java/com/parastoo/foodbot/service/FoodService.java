package com.parastoo.foodbot.service;

import com.parastoo.foodbot.model.Food;
import com.parastoo.foodbot.repository.FoodRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;
import java.util.List;


@Service
public class FoodService {

    private final FoodRepository foodRepository;

    public FoodService(FoodRepository foodRepository) {
        this.foodRepository = foodRepository;
    }

    @Transactional(readOnly = true)
    public List<Food> listActiveFoods() {
        return foodRepository.findByActiveTrue();
    }

    @Transactional(readOnly = true)
    public Food getByCodeOrThrow(String code) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("Food code is required");
        }
        return foodRepository.findByCode(code.trim())
                .orElseThrow(() -> new IllegalArgumentException("Invalid food code: " + code));
    }

    @Transactional(readOnly = true)
    public Optional<Food> getByCode(String code) {
        if (code == null || code.isBlank()) {
            return Optional.empty();
        }
        return foodRepository.findByCode(code.trim());
    }

    @Transactional(readOnly = true)
    public Food getByIdOrThrow(Long id) {
        return foodRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Food not found: " + id));
    }

    @Transactional(readOnly = true)
    public String buildMenuText() {
        List<Food> foods = listActiveFoods();
        if (foods.isEmpty()) {
            return "فعلاً غذایی ثبت نشده.";
        }

        StringBuilder sb = new StringBuilder("🍽️ منوی امروز:\n\n");
        for (Food f : foods) {
            sb.append("• ")
                    .append(f.getName())
                    .append("  (کد: ")
                    .append(f.getCode())
                    .append(")")
                    .append("\n");
        }
        sb.append("\nکد غذا را ارسال کنید (مثلاً: KB).");
        return sb.toString();
    }
}
