package com.v2v.whatsapp;

public class ChatItem {
    private String name, message, time;

    public ChatItem(String name, String message, String time) {
        this.name = name;
        this.message = message;
        this.time = time;
    }

    public String getName() { return name; }
    public String getMessage() { return message; }
    public String getTime() { return time; }
}
