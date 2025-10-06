package com.sprint_3_2.model;

import java.util.ArrayList;
import java.util.List;

public class PizzaHawainaBuilder implements PizzaBuilder {
        private String size;
        private String dough;
        private List<String> toppings = new ArrayList<>();

        @Override
        public PizzaBuilder setSize(String size){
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

        public PizzaHawaiana build() {
            return new PizzaHawaiana(size, dough, toppings);
        }
}
