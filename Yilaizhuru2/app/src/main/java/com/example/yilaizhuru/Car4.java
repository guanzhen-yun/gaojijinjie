package com.example.yilaizhuru;

//Setter函数注入
public class Car4 implements ICarInject {
    private Engine mEngine;
    private Wheel mWheel;

    public Car4() {
    }

    @Override
    public void bindEngine(Engine engine) {
        mEngine = engine;
    }

    @Override
    public void bindWheel(Wheel wheel) {
        mWheel = wheel;
    }

    class Engine {

    }

    class Wheel {

    }


}

interface ICarInject {
    void bindEngine(Car4.Engine engine);
    void bindWheel(Car4.Wheel wheel);
}
