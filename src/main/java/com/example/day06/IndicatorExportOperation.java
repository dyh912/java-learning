package com.example.day06;

public class IndicatorExportOperation extends Operation {

    private double exportArea;

    public IndicatorExportOperation(
            String operationCode,
            String operatorName,
            String operationTime,
            double exportArea) {

        super(
                operationCode,
                operatorName,
                operationTime
        );

        this.exportArea = exportArea;
    }

    public double getExportArea() {
        return exportArea;
    }

    @Override
    public void execute() {
        System.out.println("正在执行指标出库操作");
        System.out.println("出库面积：" + exportArea + "亩");
    }
}