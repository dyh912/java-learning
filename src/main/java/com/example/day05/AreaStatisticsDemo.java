package com.example.day05;

public class AreaStatisticsDemo {
    
    public static void main(String[] args) {
       double[] areas = {
        120.5,
        80.3,
        150.8,
        95.6
       };
       double total = 0;
       double max = areas[0];
       double min  = areas[0];
       for(double area : areas){
              total = total + area;
              if(area >max){
                max = area;
              }
              if(area <min){
                min = area;
              }
       }
         double average = total / areas.length;

        System.out.println("总面积：" + total);
        System.out.println("平均面积：" + average);
        System.out.println("最大面积：" + max);
        System.out.println("最小面积：" + min);
    }
}