package com.parastoo.foodbot.telegram;

import com.parastoo.foodbot.telegram.dto.UpdateDto;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class TelegramPollingRunner {

    private final TelegramClient telegramClient;
    private final TelegramUpdateHandler handler;

    private final AtomicLong offset = new AtomicLong(0);

    public TelegramPollingRunner(TelegramClient telegramClient, TelegramUpdateHandler handler) {
        this.telegramClient = telegramClient;
        this.handler = handler;
    }

    @Scheduled(fixedDelay = 1200)
    public void poll() {
        long currentOffset = offset.get();
        List<UpdateDto> updates = telegramClient.getUpdates(currentOffset);

        for (UpdateDto u : updates) {
            try {
                handler.handle(u);
            } finally {
                if (u.getUpdate_id() != null) {
                    offset.set(u.getUpdate_id() + 1);
                }
            }
        }
    }
}
