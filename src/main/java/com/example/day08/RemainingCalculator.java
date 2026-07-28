package com.example.day08;

public final class RemainingCalculator {

    private RemainingCalculator() {
        // 工具类不允许创建对象
    }

    public static double calculate(
            double inboundArea,
            double outboundArea) {

        if (inboundArea < 0) {
            throw new IllegalArgumentException(
                    "入库面积不能小于 0"
            );
        }

        if (outboundArea < 0) {
            throw new IllegalArgumentException(
                    "出库面积不能小于 0"
            );
        }

        if (outboundArea > inboundArea) {
            throw new IllegalArgumentException(
                    "出库面积不能大于入库面积"
            );
        }

        return inboundArea - outboundArea;
    }
}