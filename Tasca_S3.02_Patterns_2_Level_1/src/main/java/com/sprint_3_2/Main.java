package com.sprint_3_2;

import com.sprint_3_2.model.*;
public class Main {
    public static void main(String[] args) {

        MestrePizzer mestrePizzer = new MestrePizzer();

        PizzaHawainaBuilder pizzaHawainaBuilder = new PizzaHawainaBuilder();
        PizzaVegetarianaBuilder pizzaVegetarianaBuilder = new PizzaVegetarianaBuilder();

        mestrePizzer.makePizzaHawaina(pizzaHawainaBuilder);
        mestrePizzer.makePizzaVegetarian(pizzaVegetarianaBuilder);


        PizzaHawaiana pizzaHawaiana = pizzaHawainaBuilder.build();
        PizzaVegetariana pizzaVegetarian = pizzaVegetarianaBuilder.build();

        System.out.println(pizzaHawaiana);
        System.out.println(pizzaVegetarian);

    }
}