package com.example.day07;

public class PolymorphismDemo {

    public static void main(String[] args) {

        Operation[] operations = {
                new IndicatorImportOperation(),
                new IndicatorExportOperation(),
                new IndicatorFreezeOperation()
        };

        for (Operation operation : operations) {

            System.out.println("================================");

            System.out.println(
                    "操作名称：" +
                    operation.getOperationName()
            );

            operation.execute();
        }
    }
}