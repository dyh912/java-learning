package com.example.day07;

public class IndicatorImportOperation extends Operation {

    public IndicatorImportOperation() {
        super("指标入库");
    }

    @Override
    public void execute() {
        System.out.println(
                "正在执行：" + getOperationName()
        );

        System.out.println("校验入库指标数据");
        System.out.println("保存指标入库明细");
        System.out.println("更新指标库剩余值");
    }
}