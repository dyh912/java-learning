package com.example.day06;

public class Project {

    private String projectCode;
    private String projectName;
    private Region region;

    public Project(
            String projectCode,
            String projectName,
            Region region) {

        this.projectCode = projectCode;
        this.projectName = projectName;
        this.region = region;
    }

    public String getProjectCode() {
        return projectCode;
    }

    public String getProjectName() {
        return projectName;
    }

    public Region getRegion() {
        return region;
    }

    @Override
    public String toString() {
        return "项目编号：" + projectCode
                + "，项目名称：" + projectName
                + "，所属行政区：" + region.getRegionName();
    }
}