package com.example.day07;

public class IndicatorImportOperation
        extends Operation
        implements Printable {

    public IndicatorImportOperation() {
        super("指标入库");
    }

    @Override
    public void execute() {
        System.out.println("执行：" + getOperationName());
        System.out.println("保存指标入库明细");
        System.out.println("更新指标剩余值");
    }

    @Override
    public void printResult() {
        System.out.println("打印指标入库结果");
    }
}