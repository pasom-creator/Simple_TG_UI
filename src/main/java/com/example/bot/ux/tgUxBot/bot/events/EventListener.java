package com.example.bot.ux.tgUxBot.bot.events;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.botapimethods.BotApiMethod;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;

import java.io.Serializable;

@Component
public class EventListener {

    private final TelegramClient telegramClient;

    public EventListener(TelegramClient telegramClient) {
        this.telegramClient = telegramClient;
    }

    @org.springframework.context.event.EventListener
    public void on(MessageEvent event) throws TelegramApiException {
        BotApiMethod<? extends Serializable> message = event.getMessage();
        telegramClient.execute(message);
    }
}
