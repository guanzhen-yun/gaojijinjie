package com.test.buildermodel.classics;

public class Director {

    private Builder builder;

    public Director(Builder builder) {
        this.builder = builder;
    }

    public void buildProduct() {
        this.builder.buildPartOne();
        this.builder.buildPartTwo();
    }

    public Product getProduct() {
        return this.builder.getProduct();
    }
}
