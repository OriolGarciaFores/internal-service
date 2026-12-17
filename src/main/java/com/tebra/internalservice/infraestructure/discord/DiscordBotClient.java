package com.tebra.internalservice.infraestructure.discord;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;

@Slf4j
@Component
public class DiscordBotClient {

    private final RestClient restClient;

    public DiscordBotClient(RestClient.Builder restClientBuilder, @Value("${discord.bot.url}") String url) {
        this.restClient = restClientBuilder.baseUrl(url).build();
    }

    public void sendMessage(String ownerDiscordId, String title, String message) {
        try {
            restClient.post()
                    .uri("/discordbot-alts")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(new DiscordMessageRequest(ownerDiscordId, title, message))
                    .retrieve()
                    .toBodilessEntity();
        } catch (ResourceAccessException e) {
            log.error("DiscordBotClient sendMessage error", e);
        }
    }

    private record DiscordMessageRequest(String ownerDiscordId, String title, String message) {}
}
