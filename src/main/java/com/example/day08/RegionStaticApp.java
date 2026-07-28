package com.example.day08;

public class RegionStaticApp {

    public static void main(String[] args) {

        System.out.println(
                "创建对象之前：" + Region.getRegionCount()
        );

        Region region1 = new Region("麒麟区");
        Region region2 = new Region("沾益区");
        Region region3 = new Region("马龙区");

        System.out.println(
                "创建对象之后：" + Region.getRegionCount()
        );

        region1.printInfo();
        region2.printInfo();
        region3.printInfo();
    }
}