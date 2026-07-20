package com.example.day05;

import java.util.Arrays;

public class ArrayEqualsDemo {

    public static void main(String[] args) {

        int[] numbers1 = {10, 20, 30};
        int[] numbers2 = {10, 20, 30};
        int[] numbers3 = {30, 20, 10};

        System.out.println(
                Arrays.equals(numbers1, numbers2)
        );

        System.out.println(
                Arrays.equals(numbers1, numbers3)
        );
    }
}