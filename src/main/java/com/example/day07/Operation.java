package com.example.day07;

public abstract class Operation {

    private String operationName;

    public Operation(String operationName) {
        this.operationName = operationName;
    }

    public String getOperationName() {
        return operationName;
    }

    public abstract void execute();
}