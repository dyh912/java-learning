package com.example.day03;

public class WrapperDemo {

    public static void main(String[] args) {
        // 基本类型
        int basicNumber = 100;

        // 自动装箱：int 转 Integer
        Integer wrapperNumber = basicNumber;

        // 自动拆箱：Integer 转 int
        int result = wrapperNumber;

        System.out.println("基本类型：" + basicNumber);
        System.out.println("包装类型：" + wrapperNumber);
        System.out.println("拆箱结果：" + result);

        String text = "530000";

        // 字符串转换为整数
        int regionCode = Integer.parseInt(text);

        System.out.println("行政区代码：" + regionCode);
    }
}  