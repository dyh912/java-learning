package com.example.day06;

public class IndicatorImportOperation extends Operation {

    private double importArea;

    public IndicatorImportOperation(
            String operationCode,
            String operatorName,
            String operationTime,
            double importArea) {

        super(
                operationCode,
                operatorName,
                operationTime
        );

        this.importArea = importArea;
    }

    public double getImportArea() {
        return importArea;
    }

     @Override
    public void execute() {
        System.out.println("正在执行指标入库操作");
        System.out.println("入库面积：" + importArea + "亩");
    }

    public void printImportInformation() {
        printOperationInformation();
        System.out.println("入库面积：" + importArea + "亩");
    }
}