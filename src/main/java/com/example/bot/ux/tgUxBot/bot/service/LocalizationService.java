package com.example.bot.ux.tgUxBot.bot.service;

import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class LocalizationService {
    private final MessageSource messageSource;
    private Locale locale;

    LocalizationService(MessageSource messageSource) {
        this.messageSource = messageSource;
    }


    public String getLocalizedMessage(
//            Long chatId,
            String key,
            Object ... args
    ) {
        return messageSource.getMessage(key, args, locale);
    }

    public void setLocale(Locale locale) {
        this.locale = locale;
    }
}
