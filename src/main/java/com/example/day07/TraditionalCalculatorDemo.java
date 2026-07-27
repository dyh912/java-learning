package com.example.day07;

public class TraditionalCalculatorDemo {

    public static void main(String[] args) {

        IndicatorCalculator cultivatedLandCalculator =
                new CultivatedLandCalculator();

        IndicatorCalculator paddyFieldCalculator =
                new PaddyFieldCalculator();

        double area = 100;

        double cultivatedLandResult =
                cultivatedLandCalculator.calculate(area);

        double paddyFieldResult =
                paddyFieldCalculator.calculate(area);

        System.out.println("原始面积：" + area);
        System.out.println(
                "耕地指标：" + cultivatedLandResult
        );
        System.out.println(
                "水田指标：" + paddyFieldResult
        );
    }
}