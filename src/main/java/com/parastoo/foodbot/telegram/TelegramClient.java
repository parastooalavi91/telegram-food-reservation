package com.parastoo.foodbot.telegram;
import com.parastoo.foodbot.config.TelegramProperties;
import com.parastoo.foodbot.telegram.dto.GetUpdatesResponseDto;
import com.parastoo.foodbot.telegram.dto.UpdateDto;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class TelegramClient {
    private final TelegramProperties properties;
    private final RestTemplate restTemplate = new RestTemplate();
    public TelegramClient(TelegramProperties properties) {
        this.properties = properties;
    }
    public List<UpdateDto> getUpdates(long offset) {
        String token = properties.getToken();
        if (token == null || token.isBlank()) {
            throw new IllegalStateException("Telegram bot token is missing. Set TELEGRAM_BOT_TOKEN env var.");
        }
        String url = UriComponentsBuilder
                .fromUriString("https://api.telegram.org/bot" + token + "/getUpdates")
                .queryParam("timeout", 10)
                .queryParam("offset", offset)
                .toUriString();

        ResponseEntity<GetUpdatesResponseDto> response = restTemplate.getForEntity(url, GetUpdatesResponseDto.class);
        GetUpdatesResponseDto body = response.getBody();

        if (body == null || !body.isOk() || body.getResult() == null) {
            return Collections.emptyList();
        }

        return body.getResult();
    }

    public void sendMessage(long chatId, String text) {
        String token = properties.getToken();
        if (token == null || token.isBlank()) {
            throw new IllegalStateException("Telegram bot token is missing. Set TELEGRAM_BOT_TOKEN env var.");
        }

        String url = "https://api.telegram.org/bot" + token + "/sendMessage";

        Map<String, Object> payload = new HashMap<>();
        payload.put("chat_id", chatId);
        payload.put("text", text);

        restTemplate.postForEntity(url, payload, String.class);
    }
}