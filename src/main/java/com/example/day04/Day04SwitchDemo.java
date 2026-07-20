package com.example.day04;

public class Day04SwitchDemo {
    public static void main(String[] args) {
        String indicatorType = "05";

        switch (indicatorType) {
            case "01":
                System.out.println("新增耕地指标");
                break;
            case "05":
                System.out.println("冻结指标");
                break;
            case "06":
                System.out.println("水田规模指标");
                break;
            default:
                System.out.println("未知指标类型");
                break;
        }
    }
}
