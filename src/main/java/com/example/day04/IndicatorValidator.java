package com.example.day04;

public class IndicatorValidator {

    /**
     * 校验行政区代码。
     * 要求：不能为空，并且长度必须为6位。
     */
    public boolean isRegionCodeValid(String regionCode) {
        if (regionCode == null) {
            return false;
        }

        if (regionCode.length() != 6) {
            return false;
        }

        return true;
    }

    /**
     * 校验指标类型。
     * 当前支持：01、05、06。
     */
    public boolean isIndicatorTypeValid(String indicatorType) {
        if (indicatorType == null) {
            return false;
        }

        return switch (indicatorType) {
            case "01", "05", "06" -> true;
            default -> false;
        };
    }

    /**
     * 根据指标代码获取指标名称。
     */
    public String getIndicatorTypeName(String indicatorType) {
        if (indicatorType == null) {
            return "指标类型不能为空";
        }

        return switch (indicatorType) {
            case "01" -> "新增耕地指标";
            case "05" -> "冻结指标";
            case "06" -> "水田规模指标";
            default -> "未知指标类型";
        };
    }

    /**
     * 校验指标面积。
     */
    public boolean isAreaValid(int area) {
        return area > 0;
    }

    /**
     * 判断指标规模。
     */
    public String getAreaLevel(int area) {
        if (area <= 0) {
            return "无效面积";
        }

        if (area <= 100) {
            return "小规模指标";
        }

        if (area <= 500) {
            return "中等规模指标";
        }

        return "大规模指标";
    }

    /**
     * 完整校验一条指标数据。
     */
    public String validateRecord(
            String regionCode,
            String indicatorType,
            int area) {

        if (!isRegionCodeValid(regionCode)) {
            return "录入失败：行政区代码必须是6位";
        }

        if (!isIndicatorTypeValid(indicatorType)) {
            return "录入失败：指标类型不正确";
        }

        if (!isAreaValid(area)) {
            return "录入失败：指标面积必须大于0";
        }

        String typeName = getIndicatorTypeName(indicatorType);
        String areaLevel = getAreaLevel(area);

        return "录入成功：行政区代码=" + regionCode
                + "，指标类型=" + typeName
                + "，指标面积=" + area
                + "，指标规模=" + areaLevel;
    }
}