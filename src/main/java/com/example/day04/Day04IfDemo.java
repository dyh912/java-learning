package com.example.day04;

public class Day04IfDemo {
    public static void main(String[] args) {
        String regionCode = "530100";
        String indicatorType = "05";
        int area = 150;

        if (regionCode == null || regionCode.length() != 6) {
            System.out.println("行政区代码必须是6位");
        } else {
            System.out.println("行政区代码正确");
        }

        if ("01".equals(indicatorType)) {
            System.out.println("新增耕地指标");
        } else if ("05".equals(indicatorType)) {
            System.out.println("冻结指标");
        } else {
            System.out.println("未知指标类型");
        }

        if (area <= 0) {
            System.out.println("指标面积必须大于0");
        } else if (area <= 100) {
            System.out.println("小规模指标");
        } else if (area <= 500) {
            System.out.println("中等规模指标");
        } else {
            System.out.println("大规模指标");
        }
    }
}
