package com.example.day05;

public class IndicatorStatistics {

    private IndicatorStatistics() {
        // 工具类不需要创建对象
    }

    public static double total(double[] values) {
        validate(values);

        double total = 0;

        for (double value : values) {
            total += value;
        }

        return total;
    }

    public static double average(double[] values) {
        validate(values);

        return total(values) / values.length;
    }

    public static double max(double[] values) {
        validate(values);

        double max = values[0];

        for (double value : values) {
            if (value > max) {
                max = value;
            }
        }

        return max;
    }

    public static double min(double[] values) {
        validate(values);

        double min = values[0];

        for (double value : values) {
            if (value < min) {
                min = value;
            }
        }

        return min;
    }

    private static void validate(double[] values) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("统计数据不能为空");
        }
    }
}