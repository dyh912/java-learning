package com.example.day05;

public class DistrictIndicatorDemo {

    public static void main(String[] args) {

        String[] districtNames = {
                "麒麟区",
                "沾益区",
                "马龙区"
        };

        double[][] indicatorData = {
                {120.5, 80.3, 150.8},
                {95.6, 60.2, 130.4},
                {110.8, 75.5, 145.2}
        };

        for (int row = 0;
             row < indicatorData.length;
             row++) {

            System.out.println(
                    "行政区：" + districtNames[row]
            );

            System.out.println(
                    "耕地面积：" + indicatorData[row][0]
            );

            System.out.println(
                    "水田面积：" + indicatorData[row][1]
            );

            System.out.println(
                    "产能指标：" + indicatorData[row][2]
            );

            System.out.println("--------------------");
        }
    }
}