package com.example.day07;

public class IndicatorFreezeOperation
        extends Operation
        implements Printable {

    public IndicatorFreezeOperation() {
        super("指标冻结");
    }

    @Override
    public void execute() {
        System.out.println("执行：" + getOperationName());
        System.out.println("校验可冻结指标数量");
        System.out.println("保存指标冻结明细");
        System.out.println("更新指标冻结数量");
    }

    @Override
    public void printResult() {
        System.out.println("打印指标冻结处理结果");
    }
    public void cancelFreeze() {
        System.out.println("取消指标冻结");
    }
}