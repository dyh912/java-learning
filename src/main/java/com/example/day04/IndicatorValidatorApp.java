package com.example.day04;

public class IndicatorValidatorApp {

    public static void main(String[] args) {
        IndicatorValidator validator = new IndicatorValidator();

        String[] regionCodes = {
            "530100",
            "5301",
            "530300",
            "530400",
            "530500"
        };

        String[] indicatorTypes = {
            "05",
            "01",
            "99",
            "06",
            "01"
        };

        int[] areas = {
            150,
            100,
            200,
            0,
            600
        };

        for (int i = 0; i < regionCodes.length; i++) {
            String result = validator.validateRecord(
                    regionCodes[i],
                    indicatorTypes[i],
                    areas[i]
            );

            System.out.println("第 " + (i + 1) + " 条数据：");
            System.out.println(result);
            System.out.println();
        }
    }
}