package com.sprint_3_2.model;

import java.util.List;

public class PizzaVegetarianaBuilder extends Pizza.PizzaBuilder {

    public PizzaVegetarianaBuilder(String size, String dough){
        this.setsize(size)
                .setdough(dough)
                .addTopping("Cheese")
                .addTopping("Pineaple")
                .addTopping("Lettuce")
                .addTopping("Tomato");
    }
}

