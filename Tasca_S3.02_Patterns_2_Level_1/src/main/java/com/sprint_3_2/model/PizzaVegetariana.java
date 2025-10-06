package com.sprint_3_2.model;

import java.util.List;

public class PizzaVegetariana {
    private String size;
    private String dough;
    private List<String> toppings;

    public PizzaVegetariana(String size, String dough, List<String> toppings) {
        this.size = size;
        this.dough = dough;
        this.toppings = toppings;
    }
    @Override
    public String toString() {
        return "Pizza Vegetariana. Size: " + size + ", Dough: " + dough + ", Toppings: " + toppings;
    }
}