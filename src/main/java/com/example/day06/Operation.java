package com.example.day06;

public class Operation {

    private String operationCode;
    private String operatorName;
    private String operationTime;

    public Operation(
            String operationCode,
            String operatorName,
            String operationTime) {

        this.operationCode = operationCode;
        this.operatorName = operatorName;
        this.operationTime = operationTime;
    }

    public String getOperationCode() {
        return operationCode;
    }

    public String getOperatorName() {
        return operatorName;
    }

    public String getOperationTime() {
        return operationTime;
    }

       public void execute() {
        System.out.println("正在执行普通操作");
    }
    public void printOperationInformation() {
        System.out.println("操作编号：" + operationCode);
        System.out.println("操作人员：" + operatorName);
        System.out.println("操作时间：" + operationTime);
    }
}