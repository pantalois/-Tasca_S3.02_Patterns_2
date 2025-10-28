package com.sprint_3_2.model;

import java.util.ArrayList;
import java.util.List;

public class Broker implements Observable {

    private List<Observer> brokerageFirmsSubscribed = new ArrayList<Observer>();
    private String state;

    public Broker() {}

    @Override
    public void subscribe(Observer observer) {
        this.brokerageFirmsSubscribed.add(observer);

    }
    @Override
    public void unsubscribe(Observer observer) {
        this.brokerageFirmsSubscribed.remove(observer);
    }

    public void setState(String state) {
        this.state = state;
        notifyObservers();
    }



    @Override
    public void notifyObservers() {
        for (Observer observer : this.brokerageFirmsSubscribed) {
            observer.update(this.state);
        }
    }
}
