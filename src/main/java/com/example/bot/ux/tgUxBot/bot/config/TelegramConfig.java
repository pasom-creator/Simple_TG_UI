package com.example.bot.ux.tgUxBot.bot.config;

import com.example.bot.ux.tgUxBot.bot.MainBot;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.meta.generics.TelegramClient;

@Configuration
class TelegramConfig {
    @Bean
    public TelegramClient telegramClient(MainBot mainBot) {
        return new OkHttpTelegramClient(mainBot.getBotToken());
    }
}
