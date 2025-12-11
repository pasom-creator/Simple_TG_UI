package com.example.bot.ux.tgUxBot.bot.commands;

public enum CommandName {
    ABOUT("About command"),
    LANGUAGE("Change language"),
    START("Start bot"),
    UPLOAD("Upload file");

    private final String name;

    CommandName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
