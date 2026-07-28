package com.example.day08;

public class FinalVariableDemo {

    public static void main(String[] args) {

        final double totalArea = 150.5;

        System.out.println("指标总面积：" + totalArea);

        // 下面这行代码会报错
        // 因为 final 变量只能赋值一次
        // totalArea = 200.0;
    }
}