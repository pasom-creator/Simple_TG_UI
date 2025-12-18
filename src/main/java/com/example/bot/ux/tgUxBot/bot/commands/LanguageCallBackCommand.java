package com.example.bot.ux.tgUxBot.bot.commands;

import com.example.bot.ux.tgUxBot.bot.events.MessageEvent;
import com.example.bot.ux.tgUxBot.bot.service.KeyboardService;
import com.example.bot.ux.tgUxBot.bot.service.LocalizationService;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditMessageText;
import org.telegram.telegrambots.meta.api.objects.Update;

import java.util.Locale;

@Component
public class LanguageCallBackCommand implements Command {
    private final ApplicationEventPublisher eventPublisher;
    private final LocalizationService localizationService;
    private final KeyboardService keyboardService;

    public LanguageCallBackCommand(ApplicationEventPublisher eventPublisher,
                                   LocalizationService localizationService,
                                   KeyboardService keyboardService) {
        this.eventPublisher = eventPublisher;
        this.localizationService = localizationService;
        this.keyboardService = keyboardService;
    }

    @Override
    public boolean canHandle(Update update) {
        if (!update.hasCallbackQuery()) {
            return false;
        }
        String callbackData = update.getCallbackQuery().getData();
        return callbackData.equals(LanguageCommand.LANG_RUS) ||
               callbackData.equals(LanguageCommand.LANG_EN);
    }

    @Override
    public void handle(Update update) {
        Long chatId = update.getCallbackQuery().getMessage().getChatId();
        String callbackData = update.getCallbackQuery().getData();
        int messageId = update.getCallbackQuery().getMessage().getMessageId();
        if (callbackData.equals(LanguageCommand.LANG_RUS)) {
            localizationService.setLocale(new Locale("ru"));
            changeLanguage(chatId, messageId);
        } else if (callbackData.equals(LanguageCommand.LANG_EN)) {
            localizationService.setLocale(Locale.ENGLISH);
            changeLanguage(chatId, messageId);
        }
    }

    private void changeLanguage(Long chatId, int messageId) {
        String switched = localizationService.getLocalizedMessage("language.switched");
        EditMessageText editMessage = EditMessageText
                .builder()
                .chatId(chatId)
                .messageId(messageId)
                .text(switched)
                .build();
        eventPublisher.publishEvent(new MessageEvent(this, editMessage));

        SendMessage message = SendMessage
                .builder()
                .chatId(chatId)
                .text(localizationService.getLocalizedMessage("menu.welcome"))
                .replyMarkup(keyboardService.mainMenu())
                .build();
        eventPublisher.publishEvent(new MessageEvent(this, message));
    }

    @Override
    public String getCommand() {
        return CommandName.LANGUAGE.getName();
    }
}
