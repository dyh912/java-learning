package com.example.day06;

public class OperationApp {

    public static void main(String[] args) {

        IndicatorImportOperation importOperation =
                new IndicatorImportOperation(
                        "CZ001",
                        "张三",
                        "2026-07-22",
                        120.5
                );

        IndicatorExportOperation exportOperation =
                new IndicatorExportOperation(
                        "CZ002",
                        "李四",
                        "2026-07-22",
                        80.3
                );

        importOperation.execute();

        System.out.println("----------------");

        exportOperation.execute();
    }
}