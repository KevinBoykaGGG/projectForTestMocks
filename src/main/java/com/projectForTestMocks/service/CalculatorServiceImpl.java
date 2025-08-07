package com.projectForTestMocks.service;


public class CalculatorServiceImpl {

    private Operations operations;

    public CalculatorServiceImpl(Operations operations){
        this.operations = operations;
    }

    public int calculateSum(int a , int b){
        return operations.sum(a,b);
    }
}
