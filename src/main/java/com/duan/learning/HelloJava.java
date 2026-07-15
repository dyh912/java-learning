package com.duan.learning;

public class HelloJava {

    public static void main(String[] args) {
        String name;

        if (args.length == 0 || args[0].isBlank()) {
            name = "Java Learner";
        } else {
            name = args[0].trim();
        }

        System.out.println("Hello, " + name + "!");
        System.out.println("今天是 Java 学习第 2 天。");
        System.out.println("当前 JDK 版本：" + System.getProperty("java.version"));
        System.out.println("正在学习 Maven 和 Git。");
    }
}