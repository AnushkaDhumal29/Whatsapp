package com.v2v.whatsapp;

public class StatusItem {
    String name, time;

    public StatusItem(String name, String time) {
        this.name = name;
        this.time = time;
    }

    public String getName() {
        return name;
    }
    public String getTime() {
        return time;
    }
}
