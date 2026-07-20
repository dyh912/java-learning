package com.example.day05;

public class ProjectCodeParser {

    public static void main(String[] args) {

        String projectCode = " Z53282220260102 ";

        projectCode = projectCode.trim();

        if (projectCode.isEmpty()) {
            System.out.println("项目编号不能为空");
            return;
        }

        if (!projectCode.startsWith("Z")) {
            System.out.println("项目编号必须以 Z 开头");
            return;
        }

        if (projectCode.length() != 15) {
            System.out.println("项目编号长度不正确");
            return;
        }

        String districtCode = projectCode.substring(1, 7);
        String year = projectCode.substring(7, 11);
        String sequence = projectCode.substring(11);

        System.out.println("项目编号：" + projectCode);
        System.out.println("行政区代码：" + districtCode);
        System.out.println("项目年份：" + year);
        System.out.println("项目流水号：" + sequence);
    }
}