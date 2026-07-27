package com.example.day07;

public class IndicatorExportTask
        implements Executable {

    @Override
    public void execute() {
        System.out.println("校验指标出库数据");
        System.out.println("保存指标出库明细");
        System.out.println("扣减指标库剩余值");
    }
}