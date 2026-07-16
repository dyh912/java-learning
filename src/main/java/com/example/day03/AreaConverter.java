package com.example.day03;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class AreaConverter {

    private static final BigDecimal MU_PER_HECTARE =
            new BigDecimal("15");

    private AreaConverter() {
        // 工具类不允许创建对象
    }

    /**
     * 公顷转换为亩。
     *
     * @param hectare 公顷数
     * @return 亩数
     */
    public static BigDecimal hectareToMu(BigDecimal hectare) {
        validateArea(hectare);

        return hectare
                .multiply(MU_PER_HECTARE)
                .setScale(4, RoundingMode.HALF_UP);
    }

    /**
     * 亩转换为公顷。
     *
     * @param mu 亩数
     * @return 公顷数
     */
    public static BigDecimal muToHectare(BigDecimal mu) {
        validateArea(mu);

        return mu.divide(
                MU_PER_HECTARE,
                4,
                RoundingMode.HALF_UP
        );
    }

    private static void validateArea(BigDecimal area) {
        if (area == null) {
            throw new IllegalArgumentException("面积不能为空");
        }

        if (area.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("面积不能为负数");
        }
    }
}