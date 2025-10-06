package com.sprint_3_2.model;

public class BrokerageFirm implements Observer {
    private String name;
    private Broker broker;

    public BrokerageFirm(String name, Broker broker) {
        this.name = name;
        this.broker = broker;
        this.broker.subscribe(this);
    }
    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public void update() {
        System.out.println(this.name + " has received the notification of " + this.broker.getState());
    }
}
