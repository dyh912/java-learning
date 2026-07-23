package com.example.day06;

public class IndicatorManagementApp {

    public static void main(String[] args) {

        Region region = new Region(
                "530302",
                "麒麟区"
        );

        Project project = new Project(
                "XM001",
                "麒麟区补充耕地项目",
                region
        );

        Indicator indicator = new Indicator(
                "ZB001",
                "新增耕地指标",
                120.5,
                "亩"
        );

        Operation operation =
                new IndicatorImportOperation(
                        "CZ001",
                        "张三",
                        "2026-07-23",
                        indicator.getArea()
                );

        System.out.println("云南省耕地指标管理信息");
        System.out.println("====================");

        System.out.println(region);
        System.out.println(project);
        System.out.println(indicator);
        System.out.println(operation);

        System.out.println("====================");

        operation.execute();
    }
}