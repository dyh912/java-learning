package com.example.day03;

public class IntegerCacheDemo {

    public static void main(String[] args) {
        Integer number1 = 100;
        Integer number2 = 100;

        Integer number3 = 200;
        Integer number4 = 200;

        System.out.println(number1 == number2);
        System.out.println(number3 == number4);

        System.out.println(number1.equals(number2));
        System.out.println(number3.equals(number4));
    }
}