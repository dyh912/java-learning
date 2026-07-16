package com.example.day03;

import java.math.BigDecimal;

public class AreaConverterApp {

    public static void main(String[] args) {
        BigDecimal hectare = new BigDecimal("10.5");
        BigDecimal mu = new BigDecimal("150");

        BigDecimal hectareToMuResult =
                AreaConverter.hectareToMu(hectare);

        BigDecimal muToHectareResult =
                AreaConverter.muToHectare(mu);

        System.out.println(
                hectare + " 公顷 = "
                        + hectareToMuResult + " 亩"
        );

        System.out.println(
                mu + " 亩 = "
                        + muToHectareResult + " 公顷"
        );
    }
}