package com.test.buildermodel.classics;

public class ConcreteBuilderA implements Builder {

    private Product product;

    @Override
    public void buildPartOne() {

    }

    @Override
    public void buildPartTwo() {

    }

    @Override
    public Product getProduct() {
        return product;
    }
}
