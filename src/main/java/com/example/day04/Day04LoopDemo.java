package com.example.day04;

public class Day04LoopDemo {

    public static void main(String[] args) {
        System.out.println("===== for 循环 =====");
        forDemo();

        System.out.println("===== 求和 =====");
        sumDemo();

        System.out.println("===== while 循环 =====");
        whileDemo();

        System.out.println("===== do-while 循环 =====");
        doWhileDemo();

        System.out.println("===== 增强 for 循环 =====");
        enhancedForDemo();
    }

    public static void forDemo() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("正在处理第 " + i + " 条指标数据");
        }
    }

    public static void sumDemo() {
        int sum = 0;

        for (int i = 1; i <= 5; i++) {
            sum += i;
        }

        System.out.println("1 到 5 的总和：" + sum);
    }

    public static void whileDemo() {
        int i = 1;

        while (i <= 5) {
            System.out.println("while 第 " + i + " 次执行");
            i++;
        }
    }

    public static void doWhileDemo() {
        int i = 1;

        do {
            System.out.println("do-while 第 " + i + " 次执行");
            i++;
        } while (i <= 5);
    }

    public static void enhancedForDemo() {
        String[] regionCodes = {
            "530100",
            "530300",
            "530400"
        };

        for (String regionCode : regionCodes) {
            System.out.println("正在处理行政区：" + regionCode);
        }
    }
}
