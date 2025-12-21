package com.parastoo.foodbot.telegram;

import com.parastoo.foodbot.telegram.dto.UpdateDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClientException;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Slf4j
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

        final List<UpdateDto> updates;
        try {
            updates = telegramClient.getUpdates(currentOffset);
        } catch (ResourceAccessException ex) {
            log.warn("Telegram API not reachable (offset={}): {}", currentOffset, ex.getMessage());
            return;
        } catch (RestClientException ex) {
            log.warn("Telegram API error (offset={}): {}", currentOffset, ex.getMessage());
            return;
        } catch (Exception ex) {
            log.error("Unexpected polling error (offset={})", currentOffset, ex);
            return;
        }

        for (UpdateDto u : updates) {
            try {
                handler.handle(u);
            } catch (Exception ex) {
                log.error("Error handling update (updateId={}): {}", safeUpdateId(u), ex.getMessage(), ex);
            } finally {
                Long updateId = (u != null) ? u.getUpdate_id() : null;
                if (updateId != null) {
                    offset.set(updateId + 1);
                }
            }
        }
    }

    private Long safeUpdateId(UpdateDto u) {
        return (u == null) ? null : u.getUpdate_id();
    }
}
