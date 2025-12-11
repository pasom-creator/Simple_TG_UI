package com.example.bot.ux.tgUxBot.bot.commands;

import com.example.bot.ux.tgUxBot.bot.events.MessageEvent;
import com.example.bot.ux.tgUxBot.bot.service.LocalizationService;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboard;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardRow;

import java.util.ArrayList;
import java.util.List;

@Component
public class LanguageCommand implements Command{

    public static final String LANG_RUS = "lang_rus";
    public static final String LANG_EN = "lang_en";
    private final ApplicationEventPublisher eventPublisher;
    private final LocalizationService localizationService;

    public LanguageCommand(ApplicationEventPublisher eventPublisher, LocalizationService localizationService) {
        this.eventPublisher = eventPublisher;
        this.localizationService = localizationService;
    }

    @Override
    public boolean canHandle(Update update) {
        if (!update.hasMessage() || !update.getMessage().hasText()) {
            return false;
        }
        String localizedMessage = localizationService.getLocalizedMessage("menu.language");
        return update.getMessage().getText().equals(localizedMessage);
    }

    @Override
    public void handle(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            long chatId = update.getMessage().getChatId();
            String localizedMessage = localizationService.getLocalizedMessage("language.select");

            SendMessage message = SendMessage // Create a message object
                    .builder()
                    .chatId(chatId)
                    .text(localizedMessage)
                    .replyMarkup(languageInline())
                    .build();
            eventPublisher.publishEvent(new MessageEvent(this, message));
        }
    }

    private ReplyKeyboard languageInline() {
        List<InlineKeyboardRow> rows = new ArrayList<>();
        rows.add(new InlineKeyboardRow(InlineKeyboardButton.builder()
                .text(localizationService.getLocalizedMessage("language.ru"))
                .callbackData(LANG_RUS)
                .build()));
        rows.add(new InlineKeyboardRow(InlineKeyboardButton.builder()
                .text(localizationService.getLocalizedMessage("language.en"))
                .callbackData(LANG_EN)
                .build()));
        return InlineKeyboardMarkup.builder().keyboard(rows).build();
    }

    @Override
    public String getCommand() {
        return CommandName.LANGUAGE.getName();
    }
}
