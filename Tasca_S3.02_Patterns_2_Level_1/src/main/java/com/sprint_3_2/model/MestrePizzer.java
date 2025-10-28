package com.sprint_3_2.model;

import java.util.Arrays;





public class MestrePizzer {

    public Pizza createHawaiian(String size, String dough) {
        return new PizzaHawaianaBuilder(size, dough).build();

    }

    public Pizza createVegetarian(String size, String dough) {
        return new PizzaVegetarianaBuilder(size, dough).build();
    }
}