package com.example.day07;

public class PaddyFieldCalculator
        implements IndicatorCalculator {

    @Override
    public double calculate(double area) {
        return area * 0.6;
    }
}