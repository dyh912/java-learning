package com.example.day04;

public class Day04ControlDemo {
    public static void main(String[] args) {
        breakDemo();
    }

    public static void breakDemo() {
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                break;
            }

            System.out.println("正在处理第 " + i + " 条数据");
        }

        System.out.println("循环已经结束");
    }
}
