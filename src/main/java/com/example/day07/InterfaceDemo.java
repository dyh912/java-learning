package com.example.day07;

public class InterfaceDemo {

    public static void main(String[] args) {

        Executable[] tasks = {
                new IndicatorImportTask(),
                new IndicatorExportTask()
        };

        for (Executable task : tasks) {

            System.out.println("====================");

            task.execute();
        }
    }
}