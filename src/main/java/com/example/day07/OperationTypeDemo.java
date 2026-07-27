package com.example.day07;

public class OperationTypeDemo {

    public static void main(String[] args) {

        Operation[] operations = {
                new IndicatorImportOperation(),
                new IndicatorExportOperation(),
                new IndicatorFreezeOperation()
        };

        for (Operation operation : operations) {

            System.out.println("====================");

            operation.execute();

            if (operation instanceof
                    IndicatorFreezeOperation freezeOperation) {

                freezeOperation.cancelFreeze();
            }
        }
    }
}
