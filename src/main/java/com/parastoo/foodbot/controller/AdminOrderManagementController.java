package com.parastoo.foodbot.controller;

import com.parastoo.foodbot.model.FoodOrder;
import com.parastoo.foodbot.service.AdminOrderManagementService;
import com.parastoo.foodbot.telegram.dto.UpdateOrderStatusRequestDto;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/orders")
public class AdminOrderManagementController {

    private final AdminOrderManagementService adminOrderManagementService;

    public AdminOrderManagementController(AdminOrderManagementService adminOrderManagementService) {
        this.adminOrderManagementService = adminOrderManagementService;
    }

    @PutMapping("/{id}/status")
    public FoodOrder updateStatus(@PathVariable Long id,
                                  @RequestBody UpdateOrderStatusRequestDto req) {
        return adminOrderManagementService.updateStatus(id, req.getStatus());
    }
}