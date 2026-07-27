package com.example.day07;

public class IndicatorExportOperation extends Operation {

    public IndicatorExportOperation() {
        super("指标出库");
    }

    @Override
    public void execute() {
        System.out.println(
                "正在执行：" + getOperationName()
        );

        System.out.println("校验项目占用指标");
        System.out.println("保存指标出库明细");
        System.out.println("扣减指标库剩余值");
    }
}