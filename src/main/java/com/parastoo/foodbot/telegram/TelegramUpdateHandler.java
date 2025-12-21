package com.parastoo.foodbot.telegram;

import com.parastoo.foodbot.enums.UserState;
import com.parastoo.foodbot.model.FoodOrder;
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
        Long chatId = update.getMessage().getChat().getId();
        Long telegramUserId = update.getMessage().getFrom().getId();
        String firstName = update.getMessage().getFrom().getFirst_name();
        String username = update.getMessage().getFrom().getUsername();
        String text = update.getMessage().getText();
        if (text == null) {
            telegramClient.sendMessage(chatId, "⛔ فقط پیام متنی پشتیبانی می‌شود");
            return;
        }

        text = text.trim();

        TelegramUser user =
                userService.getOrCreate(telegramUserId, username, firstName);

        if (text.equalsIgnoreCase("/start") || text.equalsIgnoreCase("menu")) {
            telegramClient.sendMessage(chatId, foodService.buildMenuText());
            return;
        }

        if (user.getState() == UserState.WAITING_FOR_CONFIRMATION) {

            if (text.equalsIgnoreCase("بله") || text.equalsIgnoreCase("yes")) {
                FoodOrder order = orderService.getByIdOrThrow(user.getPendingOrderId());
                orderService.confirmOrder(order);
                userService.resetConversation(user);

                telegramClient.sendMessage(chatId, "✅ سفارش شما نهایی شد.");
                return;
            }

            if (text.equalsIgnoreCase("خیر") || text.equalsIgnoreCase("نه") || text.equalsIgnoreCase("no")) {
                FoodOrder order = orderService.getByIdOrThrow(user.getPendingOrderId());
                orderService.cancelOrder(order);
                userService.resetConversation(user);

                telegramClient.sendMessage(chatId, "❌ سفارش لغو شد.");
                return;
            }

            telegramClient.sendMessage(chatId, "لطفاً فقط «بله» یا «خیر» ارسال کنید.");
            return;
        }

        try {
            FoodOrder order = orderService.createOrder(telegramUserId, text);
            userService.setPendingOrder(user, order.getId());

            telegramClient.sendMessage(chatId,
                    "✅ سفارش شما ثبت شد: " + text + "\n" +
                            "آیا تایید می‌کنید؟ (بله/خیر)");

        } catch (IllegalArgumentException ex) {
            telegramClient.sendMessage(chatId,
                    "❌ آیتم نامعتبر است. برای دیدن منو «menu» را بفرست.");
        }
    }
}
