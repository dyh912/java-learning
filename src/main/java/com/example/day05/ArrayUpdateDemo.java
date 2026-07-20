package com.example.day05;

import java.util.Arrays;

public class ArrayUpdateDemo {

    public static void main(String[] args) {

        double[] areas = {120.5, 80.3, 150.8};

        System.out.println(
                "修改前：" + Arrays.toString(areas)
        );

        areas[1] = 100.0;

        System.out.println(
                "修改后：" + Arrays.toString(areas)
        );
    }
}
