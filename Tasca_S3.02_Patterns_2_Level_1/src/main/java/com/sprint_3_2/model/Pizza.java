package com.sprint_3_2.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pizza {

    private final String size;
    private final String dough;
    private final List<String> toppings;

    private Pizza(PizzaBuilder builder) {
        this.size = builder.size;
        this.dough = builder.dough;
        this.toppings = Collections.unmodifiableList(new ArrayList<>(builder.toppings));
    }

    @Override
    public String toString() {
        return "Pizza { size='" + size + '\'' +
                ", dough='" + dough + '\'' +
                ", toppings=" + toppings +
                " }";
    }

    public static class PizzaBuilder {

        private String size;
        private String dough;
        private List<String> toppings = new ArrayList<>();

        public PizzaBuilder setsize(String size) {
            this.size = size;
            return this;
        }

        public PizzaBuilder setdough(String dough) {
            this.dough = dough;
            return this;
        }

        public PizzaBuilder addTopping(String topping) {
            this.toppings.add(topping);
            return this;
        }


        public Pizza build() {
            return new Pizza(this);
        }
    }
}