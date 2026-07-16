package com.example.yilaizhuru;

//Setter函数注入
public class Car3 {
    private Engine mEngine;
    private Wheel mWheel;

    public Car3() {
    }

    public void setEngine(Engine engine) {
        mEngine = engine;
    }

    public void setWheel(Wheel wheel) {
        mWheel = wheel;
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
