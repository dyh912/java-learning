package com.example.day07;

public class LambdaCalculatorDemo {

    public static void main(String[] args) {

        IndicatorCalculator calculator =
                area -> area * 0.6;

        double result = calculator.calculate(100);

        System.out.println("计算结果：" + result);
    }
}