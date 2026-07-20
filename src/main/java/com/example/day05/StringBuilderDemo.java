package com.example.day05;

public class StringBuilderDemo {

    public static void main(String[] args) {

        StringBuilder builder = new StringBuilder();

        builder.append("行政区：");
        builder.append("麒麟区");
        builder.append("\n");
        builder.append("指标类型：");
        builder.append("水田指标");
        builder.append("\n");
        builder.append("指标面积：");
        builder.append(120.5);
        builder.append("亩");

        String result = builder.toString();

        System.out.println(result);
    }
}