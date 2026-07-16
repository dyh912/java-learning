package com.example.day03;

public class BasicTypeDemo {

    public static void main(String[] args) {
        byte level = 10;
        short year = 2026;
        int projectCount = 125;
        long population = 1_400_000_000L;

        float rate = 3.14F;
        double area = 125.68;

        char grade = 'A';
        boolean completed = false;

        String regionName = "云南省";

        System.out.println("等级：" + level);
        System.out.println("年份：" + year);
        System.out.println("项目数量：" + projectCount);
        System.out.println("人口数量：" + population);
        System.out.println("比率：" + rate);
        System.out.println("面积：" + area);
        System.out.println("等级字符：" + grade);
        System.out.println("是否完成：" + completed);
        System.out.println("行政区名称：" + regionName);
    }
}