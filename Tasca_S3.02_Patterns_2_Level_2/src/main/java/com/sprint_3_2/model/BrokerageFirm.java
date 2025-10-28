package com.sprint_3_2.model;

public class BrokerageFirm implements Observer {
    private String name;

    public BrokerageFirm(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    @Override
    public void update(String message) {
        System.out.println(this.name + " has received the notification of " + message);
    }
}
