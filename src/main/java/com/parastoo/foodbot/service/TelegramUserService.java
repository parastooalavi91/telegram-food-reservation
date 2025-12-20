package com.parastoo.foodbot.service;

import com.parastoo.foodbot.enums.UserState;
import com.parastoo.foodbot.model.TelegramUser;
import com.parastoo.foodbot.repository.TelegramUserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class TelegramUserService {

    private final TelegramUserRepository telegramUserRepository;

    public TelegramUserService(TelegramUserRepository telegramUserRepository) {
        this.telegramUserRepository = telegramUserRepository;
    }

    @Transactional
    public TelegramUser getOrCreate(Long telegramUserId, String username, String firstName) {
        TelegramUser user = telegramUserRepository.findByTelegramUserId(telegramUserId)
                .orElseGet(() -> {
                    TelegramUser u = new TelegramUser();
                    u.setTelegramUserId(telegramUserId);
                    u.setState(UserState.IDLE);
                    return u;
                });

        if (username != null) user.setUsername(username);
        if (firstName != null) user.setFirstName(firstName);

        return telegramUserRepository.save(user);
    }

    @Transactional
    public TelegramUser setState(TelegramUser user, UserState state) {
        user.setState(state);
        return telegramUserRepository.save(user);
    }

    @Transactional
    public TelegramUser setPendingFood(TelegramUser user, Long foodId) {
        user.setPendingFoodId(foodId);
        return telegramUserRepository.save(user);
    }

    @Transactional
    public TelegramUser setPendingQuantity(TelegramUser user, Integer qty) {
        user.setPendingQuantity(qty);
        return telegramUserRepository.save(user);
    }

    @Transactional
    public TelegramUser resetConversation(TelegramUser user) {
        user.setState(UserState.IDLE);
        user.setPendingFoodId(null);
        user.setPendingQuantity(null);
        return telegramUserRepository.save(user);
    }
}
