package com.example.day06;

public class IndicatorApp {

    public static void main(String[] args) {

        Indicator indicator = new Indicator(
                "ZB001",
                "补充耕地指标",
                120.5,
                "亩"
        );

        System.out.println(indicator);
    }
}