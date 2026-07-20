package com.example.day05;

import java.util.Arrays;

public class ArrayCreateDemo {

    public static void main(String[] args) {

        // 第一种：直接赋值
        double[] areas1 = {120.5, 80.3, 150.8};

        // 第二种：使用 new 创建并赋值
        double[] areas2 = new double[]{200.5, 160.3, 95.8};

        // 第三种：先创建长度，再逐个赋值
        double[] areas3 = new double[3];

        System.out.println(
                "areas3 刚创建：" + Arrays.toString(areas3)
        );

        areas3[0] = 300.5;
        areas3[1] = 260.8;
        areas3[2] = 188.6;

        System.out.println(
                "第一种数组：" + Arrays.toString(areas1)
        );

        System.out.println(
                "第二种数组：" + Arrays.toString(areas2)
        );

        System.out.println(
                "第三种数组：" + Arrays.toString(areas3)
        );
        
    }
}
