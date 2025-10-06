package com.sprint_3_2.model;

import java.util.List;

public class PizzaVegetarianaBuilder implements PizzaBuilder{
    private String size;
    private String dough;
    private List<String> toppings;

    @Override
    public PizzaBuilder setSize(String size) {
        this.size = size;
        return this;
    }

    @Override
    public PizzaBuilder setDough(String dough) {
        this.dough = dough;
        return this;
    }

    @Override
    public PizzaBuilder setToppings(List<String> toppings) {
        this.toppings = toppings;
        return this;
    }

    public PizzaVegetariana build() {
        return new PizzaVegetariana(size, dough, toppings);
    }
}
