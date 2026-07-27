package com.example.day07;

public interface Printable {

    void printResult();

    default void printSeparator() {
        System.out.println("====================");
    }

    static void printTitle() {
        System.out.println("云南省指标业务处理结果");
    }
}