package com.example.day06;

public class Region {

    private String regionCode;
    private String regionName;

    public Region(
            String regionCode,
            String regionName) {

        this.regionCode = regionCode;
        this.regionName = regionName;
    }

    public String getRegionCode() {
        return regionCode;
    }

    public String getRegionName() {
        return regionName;
    }

    @Override
    public String toString() {
        return "行政区代码：" + regionCode
                + "，行政区名称：" + regionName;
    }
}