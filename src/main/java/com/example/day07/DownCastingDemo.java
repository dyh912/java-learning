package com.example.day07;

public class DownCastingDemo {

    public static void main(String[] args) {

        Operation operation =
                new IndicatorFreezeOperation();

        operation.execute();

        IndicatorFreezeOperation freezeOperation =
                (IndicatorFreezeOperation) operation;

        freezeOperation.cancelFreeze();
    }
}