package com.example.yilaizhuru;

//构造函数注入
public class Car2 {
    private Engine mEngine;
    private Wheel mWheel;

    public Car2(Engine engine, Wheel wheel) {
        mEngine = engine;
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
