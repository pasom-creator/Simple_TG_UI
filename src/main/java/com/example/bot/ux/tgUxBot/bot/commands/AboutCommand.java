package com.example.bot.ux.tgUxBot.bot.commands;

import com.example.bot.ux.tgUxBot.bot.events.MessageEvent;
import com.example.bot.ux.tgUxBot.bot.service.LocalizationService;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

@Component
public class AboutCommand implements Command{
    private final ApplicationEventPublisher eventPublisher;
    private final LocalizationService localizationService;

    public AboutCommand(ApplicationEventPublisher eventPublisher, LocalizationService localizationService) {
        this.eventPublisher = eventPublisher;
        this.localizationService = localizationService;
    }

    @Override
    public boolean canHandle(Update update) {
        if (!update.hasMessage() || !update.getMessage().hasText()) {
            return false;
        }
//        Long chatId = update.getMessage().getChatId();
        String localizedMessage = localizationService.getLocalizedMessage("menu.about");
        return update.getMessage().getText().equals(localizedMessage);
    }

    @Override
    public void handle(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            long chatId = update.getMessage().getChatId();
            String localizedMessage = localizationService.getLocalizedMessage("system.about");
            SendMessage message = SendMessage // Create a message object
                    .builder()
                    .chatId(chatId)
                    .text(localizedMessage)
                    .build();
            eventPublisher.publishEvent(new MessageEvent(this, message));
        }
    }

    @Override
    public String getCommand() {
        return CommandName.ABOUT.getName();
    }
}
