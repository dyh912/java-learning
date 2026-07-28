package com.example.day08;

public class IndicatorConstantsApp {

    public static void main(String[] args) {

        System.out.println(
                "面积单位："
                        + IndicatorConstants.UNIT_MU
        );

        System.out.println(
                "耕地指标代码："
                        + IndicatorConstants.CULTIVATED_LAND_CODE
        );

        System.out.println(
                "水田指标代码："
                        + IndicatorConstants.PADDY_FIELD_CODE
        );

        System.out.println(
                "产能指标代码："
                        + IndicatorConstants.CAPACITY_CODE
        );
    }
}