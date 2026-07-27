package com.example.day07;

public class IndicatorCalculationApp {

    public static void main(String[] args) {

        double projectArea = 150;

        IndicatorCalculator cultivatedLandRule =
                area -> area;

        IndicatorCalculator paddyFieldRule =
                area -> area * 0.4;

        IndicatorCalculator capacityRule =
                area -> area * 1.5;

        calculateAndPrint(
                "建设项目耕地指标",
                projectArea,
                cultivatedLandRule
        );

        calculateAndPrint(
                "建设项目水田指标",
                projectArea,
                paddyFieldRule
        );

        calculateAndPrint(
                "建设项目产能指标",
                projectArea,
                capacityRule
        );
    }

    public static void calculateAndPrint(
            String indicatorName,
            double originalArea,
            IndicatorCalculator calculator) {

        double result =
                calculator.calculate(originalArea);

        System.out.println("====================");
        System.out.println("指标名称：" + indicatorName);
        System.out.println("原始面积：" + originalArea);
        System.out.println("计算结果：" + result);
    }
}