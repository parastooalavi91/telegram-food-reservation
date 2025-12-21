package com.parastoo.foodbot.controller;

import com.parastoo.foodbot.service.AdminFoodService;
import com.parastoo.foodbot.telegram.dto.CreateFoodRequestDto;
import com.parastoo.foodbot.model.Food;
import com.parastoo.foodbot.telegram.dto.ToggleFoodActiveRequestDto;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/foods")
public class AdminFoodController {

    private final AdminFoodService adminFoodService;

    public AdminFoodController(AdminFoodService adminFoodService) {
        this.adminFoodService = adminFoodService;
    }

    @PostMapping
    public Food createFood(@RequestBody CreateFoodRequestDto req) {
        return adminFoodService.createFood(req);
    }

    @PutMapping("/{id}/activate")
    public Food activateFood(@PathVariable Long id,
                             @RequestBody ToggleFoodActiveRequestDto req) {
        return adminFoodService.toggleActive(id, req.isActive());
    }
}