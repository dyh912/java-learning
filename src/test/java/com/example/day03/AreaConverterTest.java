package com.example.day03;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AreaConverterTest {

    @Test
    void shouldConvertHectareToMu() {
        BigDecimal hectare = new BigDecimal("10");

        BigDecimal actual =
                AreaConverter.hectareToMu(hectare);

        BigDecimal expected =
                new BigDecimal("150.0000");

        assertEquals(expected, actual);
    }

    @Test
    void shouldConvertMuToHectare() {
        BigDecimal mu = new BigDecimal("30");

        BigDecimal actual =
                AreaConverter.muToHectare(mu);

        BigDecimal expected =
                new BigDecimal("2.0000");

        assertEquals(expected, actual);
    }

    @Test
    void shouldAllowZeroArea() {
        BigDecimal actual =
                AreaConverter.hectareToMu(BigDecimal.ZERO);

        BigDecimal expected =
                new BigDecimal("0.0000");

        assertEquals(expected, actual);
    }

    @Test
    void shouldRejectNegativeArea() {
        IllegalArgumentException exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () -> AreaConverter.hectareToMu(
                                new BigDecimal("-10")
                        )
                );

        assertEquals(
                "面积不能为负数",
                exception.getMessage()
        );
    }

    @Test
    void shouldRejectNullArea() {
        IllegalArgumentException exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () -> AreaConverter.hectareToMu(null)
                );

        assertEquals(
                "面积不能为空",
                exception.getMessage()
        );
    }
}