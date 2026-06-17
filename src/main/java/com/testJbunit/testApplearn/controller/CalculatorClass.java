package com.testJbunit.testApplearn.controller;

public class CalculatorClass {

    private int a;
    private int b;
    private int result;

    public CalculatorClass(int a, int b ) {
        this.a = a;
        this.b = b;
    }


    
    public int add(int a, int b) {
        this.result = a + b;
        return this.result;
    }
    

    public boolean status() {
        return this.result > 0;
    }
    

    public String name() {
        return null;
    }
    

    public String description() {
        return "hello daoui is her known for his good work and his good heart";
    }


    public int divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero is not allowed");
        }

        return a / b;
    }


    public int getA() {
        return this.a;
    }

    public void setA(int a) {
        this.a = a;
    }

    public int getB() {
        return this.b;
    }

    public void setB(int b) {
        this.b = b;
    }

    public int getResult() {
        return this.result;
    }

    public void setResult(int result) {
        this.result = result;
    }


}
