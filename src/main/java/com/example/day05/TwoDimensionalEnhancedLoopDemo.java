package com.example.day05;

public class TwoDimensionalEnhancedLoopDemo {

    public static void main(String[] args) {

        double[][] indicatorData = {
                {120.5, 80.3, 150.8},
                {95.6, 60.2, 130.4},
                {110.8, 75.5, 145.2}
        };

        for (double[] rowData : indicatorData) {

            for (double value : rowData) {
                System.out.print(value + " ");
            }

            System.out.println();
        }
    }
}