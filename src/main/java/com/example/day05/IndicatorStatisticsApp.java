package com.example.day05;

public class IndicatorStatisticsApp {

    public static void main(String[] args) {

        double[] areas = {
                120.5,
                80.3,
                150.8,
                95.6
        };

        double total =
                IndicatorStatistics.total(areas);

        double average =
                IndicatorStatistics.average(areas);

        double max =
                IndicatorStatistics.max(areas);

        double min =
                IndicatorStatistics.min(areas);

        System.out.println("指标总量：" + total);
        System.out.println("指标平均值：" + average);
        System.out.println("最大指标值：" + max);
        System.out.println("最小指标值：" + min);
    }
}
