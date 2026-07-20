package com.example.day05;

public class StringSubstringDemo {

    public static void main(String[] args) {

        String projectCode = "Z53282220260102";

        String regionCode = projectCode.substring(1, 7);
        String year = projectCode.substring(7, 11);
        String sequence = projectCode.substring(11);

        System.out.println("行政区代码：" + regionCode);
        System.out.println("年份：" + year);
        System.out.println("流水号：" + sequence);
    }
}