package com.example.day08;

public class RemainingCalculatorApp {

    public static void main(String[] args) {

        double inboundArea = 500.0;
        double outboundArea = 120.5;

        double remainingArea =
                RemainingCalculator.calculate(
                        inboundArea,
                        outboundArea
                );

        System.out.println("====================");
        System.out.println("指标入库面积：" + inboundArea);
        System.out.println("指标出库面积：" + outboundArea);
        System.out.println("指标剩余面积：" + remainingArea);
        System.out.println(
                "面积单位：" + IndicatorConstants.UNIT_MU
        );
    }
}