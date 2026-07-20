package com.example.day05;

import java.util.Arrays;

public class IndicatorArrayToolDemo {

    public static void main(String[] args) {

        double[] indicatorAreas = {
                120.5,
                80.3,
                150.8,
                95.6
        };

        System.out.println(
                "原始指标数据："
                        + Arrays.toString(indicatorAreas)
        );

        double[] sortedAreas = Arrays.copyOf(
                indicatorAreas,
                indicatorAreas.length
        );

        Arrays.sort(sortedAreas);

        System.out.println(
                "排序后的指标数据："
                        + Arrays.toString(sortedAreas)
        );

        double targetArea = 120.5;

        int index = Arrays.binarySearch(
                sortedAreas,
                targetArea
        );

        if (index >= 0) {
            System.out.println(
                    "找到指标面积 " + targetArea
                            + "，排序后的下标为：" + index
            );
        } else {
            System.out.println(
                    "没有找到指标面积：" + targetArea
            );
        }

        System.out.println(
                "原数组仍然是："
                        + Arrays.toString(indicatorAreas)
        );
    }
}