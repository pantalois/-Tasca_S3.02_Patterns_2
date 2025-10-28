package com.sprint_3_2.model;

public class PizzaHawaianaBuilder extends Pizza.PizzaBuilder {

        public PizzaHawaianaBuilder(String size, String dough){
            this.setsize(size)
                    .setdough(dough)
                    .addTopping("Cheese")
                    .addTopping("Pineaple")
                    .addTopping("Sauce")
                    .addTopping("Tomato");
        }
}
