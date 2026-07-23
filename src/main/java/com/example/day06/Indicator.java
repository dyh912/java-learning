package com.example.day06;

public class Indicator {

    private String indicatorCode;
    private String indicatorName;
    private double area;
    private String unit;

    public Indicator(
            String indicatorCode,
            String indicatorName,
            double area,
            String unit) {

        this.indicatorCode = indicatorCode;
        this.indicatorName = indicatorName;
        this.area = area;
        this.unit = unit;
    }

    public String getIndicatorCode() {
        return indicatorCode;
    }

    public String getIndicatorName() {
        return indicatorName;
    }

    public double getArea() {
        return area;
    }

    public String getUnit() {
        return unit;
    }

    @Override
    public String toString() {
        return "指标编号：" + indicatorCode
                + "，指标名称：" + indicatorName
                + "，指标面积：" + area
                + unit;
    }
}