package com.example.day07;

public class MultiLineLambdaDemo {

    public static void main(String[] args) {

        IndicatorCalculator calculator = area -> {

            System.out.println("正在计算指标");
            System.out.println("输入面积：" + area);

            double result = area * 0.6;

            System.out.println("计算完成");

            return result;
        };

        double result = calculator.calculate(100);

        System.out.println("最终结果：" + result);
    }
}