package com.example.day08;

public class Region {

    private String regionName;

    private static String systemName =
            "云南省耕地占补平衡动态监管系统";

    private static int regionCount = 0;

    public Region(String regionName) {
        this.regionName = regionName;

        regionCount++;
    }

    public void printInfo() {
        System.out.println("行政区：" + regionName);
        System.out.println("所属系统：" + systemName);
    }

    public static int getRegionCount() {
        return regionCount;
    }

    public static String getSystemName() {
        return systemName;
    }
}