package com.parastoo.foodbot.telegram;

import com.parastoo.foodbot.telegram.dto.MessageDto;
import com.parastoo.foodbot.telegram.dto.UpdateDto;
import com.parastoo.foodbot.model.Food;
import com.parastoo.foodbot.model.TelegramUser;
import com.parastoo.foodbot.service.FoodOrderService;
import com.parastoo.foodbot.service.FoodService;
import com.parastoo.foodbot.service.TelegramUserService;
import org.springframework.stereotype.Component;

@Component
public class TelegramUpdateHandler {

    private final TelegramClient telegramClient;
    private final TelegramUserService userService;
    private final FoodService foodService;
    private final FoodOrderService orderService;

    public TelegramUpdateHandler(
            TelegramClient telegramClient,
            TelegramUserService userService,
            FoodService foodService,
            FoodOrderService orderService
    ) {
        this.telegramClient = telegramClient;
        this.userService = userService;
        this.foodService = foodService;
        this.orderService = orderService;
    }

    public void handle(UpdateDto update) {
        if (update == null || update.getMessage() == null) return;

        MessageDto msg = update.getMessage();
        if (msg.getChat() == null || msg.getFrom() == null) return;

        Long chatId = msg.getChat().getId();
        Long telegramUserId = msg.getFrom().getId();
        String username = msg.getFrom().getUsername();
        String firstName = msg.getFrom().getFirst_name();

        String text = msg.getText();
        if (text == null) {
            telegramClient.sendMessage(chatId, "فقط پیام متنی پشتیبانی می‌شود 🙂");
            return;
        }

        text = text.trim();

        TelegramUser user = userService.getOrCreate(telegramUserId, username, firstName);

        if (text.equalsIgnoreCase("/start") || text.equalsIgnoreCase("menu")) {
            telegramClient.sendMessage(chatId, foodService.buildMenuText());
            return;
        }

        try {
            Food food = foodService.getByCodeOrThrow(text);
            orderService.createOrder(user, food, 1);
            telegramClient.sendMessage(chatId, "✅ سفارش شما ثبت شد: " + food.getName() + " (تعداد: 1)");
        } catch (IllegalArgumentException ex) {
            telegramClient.sendMessage(chatId, "کد غذا نامعتبره. لطفاً \"menu\" را بزنید تا لیست را ببینید.");
        }
    }
}
