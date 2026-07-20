package com.example.day05;

public class IndicatorReportBuilder {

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

        StringBuilder report = new StringBuilder();

        report.append("云南省指标数据统计报告")
              .append("\n")
              .append("====================")
              .append("\n");

        double allTotal = 0;

        for (int row = 0;
             row < indicatorData.length;
             row++) {

            double districtTotal = 0;

            for (int column = 0;
                 column < indicatorData[row].length;
                 column++) {

                districtTotal += indicatorData[row][column];
            }

            allTotal += districtTotal;

            double districtAverage =
                    districtTotal / indicatorData[row].length;

            report.append("行政区：")
                  .append(districtNames[row])
                  .append("\n")
                  .append("耕地指标：")
                  .append(indicatorData[row][0])
                  .append("\n")
                  .append("水田指标：")
                  .append(indicatorData[row][1])
                  .append("\n")
                  .append("产能指标：")
                  .append(indicatorData[row][2])
                  .append("\n")
                  .append("指标总量：")
                  .append(districtTotal)
                  .append("\n")
                  .append("指标平均值：")
                  .append(districtAverage)
                  .append("\n")
                  .append("--------------------")
                  .append("\n");
        }

        report.append("所有行政区指标总量：")
              .append(allTotal);

        System.out.println(report.toString());
    }
}