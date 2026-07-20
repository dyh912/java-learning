package com.example.day05;

import java.util.Arrays;

public class ArraysDemo {

    public static void main(String[] args) {

        double[] areas = {
                120.5,
                80.3,
                150.8,
                95.6
        };

        System.out.println(
                "排序前：" + Arrays.toString(areas)
        );

        Arrays.sort(areas);
        int index = Arrays.binarySearch(areas, 120.5);
        System.out.println(
                "排序后：" + Arrays.toString(areas)
        );
        System.out.println("元素 120.5 的索引：" + index);
    }
}