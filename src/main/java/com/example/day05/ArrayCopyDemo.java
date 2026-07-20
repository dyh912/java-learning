package com.example.day05;

import java.util.Arrays;

public class ArrayCopyDemo {

    public static void main(String[] args) {

        double[] originalAreas = {
                120.5,
                80.3,
                150.8,
                95.6
        };

        double[] copiedAreas = Arrays.copyOf(
                originalAreas,
                originalAreas.length
        );

        Arrays.sort(copiedAreas);

        System.out.println(
                "原数组：" + Arrays.toString(originalAreas)
        );

        System.out.println(
                "复制并排序后的数组："
                        + Arrays.toString(copiedAreas)
        );
    }
}