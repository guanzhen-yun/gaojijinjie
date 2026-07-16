package com.example.yilaizhuru;

public class Car {
    private Engine mEngine;
    private Wheel mWheel;

    public Car() {
        mEngine = new PetrolEngine();
        mWheel = new MichelinWheel();
    }

    class Engine {

    }

    class PetrolEngine extends Engine {

    }

    class MichelinWheel extends Wheel {

    }

    class Wheel {

    }
}
