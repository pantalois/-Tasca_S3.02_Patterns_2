package com.sprint_3_2;

import com.sprint_3_2.model.*;
public class Main {
    public static void main(String[] args) {

        MestrePizzer mestrePizzer = new MestrePizzer();

        Pizza hawaiana = mestrePizzer.createHawaiian("Small", "Classic");
        Pizza vegi = mestrePizzer.createHawaiian("Medium", "Thin");

        System.out.println(hawaiana);
        System.out.println(vegi);
    }
}