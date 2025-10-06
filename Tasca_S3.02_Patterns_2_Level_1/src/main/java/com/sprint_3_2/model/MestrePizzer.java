package com.sprint_3_2.model;

import java.util.List;

public class MestrePizzer {

    public MestrePizzer() {
    }

    public void makePizzaHawaina(PizzaBuilder pizzaHawaiana) {
        pizzaHawaiana.setSize("Small")
                .setDough("Classic")
                .setToppings(List.of("Cheese", "Pineaple", "Meat"));
    }

    public void makePizzaVegetarian(PizzaBuilder pizzaVegetariana) {
        pizzaVegetariana.setSize("Medium")
                .setDough("Thin")
                .setToppings(List.of("Cheese", "Onion", "Mushrooms"));
    }


}
