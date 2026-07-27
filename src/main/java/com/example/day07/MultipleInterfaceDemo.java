package com.example.day07;

public class MultipleInterfaceDemo {

    public static void main(String[] args) {

        IndicatorImportTask task =
                new IndicatorImportTask();

        task.execute();
        task.print();
    }
}