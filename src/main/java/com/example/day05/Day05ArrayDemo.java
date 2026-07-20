package com.example.day05;
import java.util.Arrays;

public class Day05ArrayDemo {

    public static void main(String[] args) {

        // 第一种方式：直接给数组赋值
        double[] indicatorAreas = {
                120.5,
                80.3,
                150.8,
                95.6
        };

        System.out.println("数组长度：" + indicatorAreas.length);

        System.out.println("第一个指标面积：" + indicatorAreas[0]);
        System.out.println("第二个指标面积：" + indicatorAreas[1]);

        System.out.println("使用普通 for 循环遍历：");

        for (int index = 0; index < indicatorAreas.length; index++) {
            System.out.println(
                    "下标：" + index
                            + "，指标面积：" + indicatorAreas[index]
            );
        }

        System.out.println("使用增强 for 循环遍历：");

        for (double area : indicatorAreas) {
            System.out.println("指标面积：" + area);
        }

        System.out.println(
                "整个数组：" + Arrays.toString(indicatorAreas)
        );
    }
}