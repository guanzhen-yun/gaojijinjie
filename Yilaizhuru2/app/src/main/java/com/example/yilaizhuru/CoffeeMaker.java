package com.example.yilaizhuru;

import javax.inject.Inject;

public class CoffeeMaker {

    @Inject
    public CoffeeMaker() {
    }

    @Inject Heater heater;
    @Inject Pump pump;

    public void brew() {
        System.out.println("brew");
    }
}
