package com.example.yilaizhuru;

import dagger.Component;

@Component(modules = DripCoffeeModule.class)
public interface CoffeeShop {
    CoffeeMaker maker();
}
