package com.example.day07;

public class FreezeOperationDemo {

    public static void main(String[] args) {

        IndicatorFreezeOperation operation =
                new IndicatorFreezeOperation();

        Printable.printTitle();

        operation.printSeparator();
        operation.execute();
        operation.printResult();
    }
}