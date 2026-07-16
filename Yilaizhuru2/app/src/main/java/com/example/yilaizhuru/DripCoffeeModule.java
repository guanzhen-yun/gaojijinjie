package com.example.yilaizhuru;

import javax.inject.Singleton;

import dagger.Module;
import dagger.Provides;

@Module
//        (  dagger的
//        injects = CoffeeApp.class
//)
public class DripCoffeeModule {
//    @Provides
//    Heater provideHeater() {
//        return new ElectricHeater();
//    }

    @Provides Pump providePump(Thermosiphon pump) {
        return pump;
    }

    @Provides @Singleton Heater provideHeater() { //单例模式
        return new ElectricHeater();
    }

    @Provides
    CoffeeMaker provideCoffeeMaker() {
        return new CoffeeMaker();
    }

}
