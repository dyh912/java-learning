package com.example.day05;

public class DistrictNameBuilderDemo {

    public static void main(String[] args) {

        String[] districtNames = {
                "麒麟区",
                "沾益区",
                "马龙区"
        };

        StringBuilder builder = new StringBuilder();

        for (int index = 0;
             index < districtNames.length;
             index++) {

            builder.append(districtNames[index]);

            if (index < districtNames.length - 1) {
                builder.append("、");
            }
        }

        String result = builder.toString();

        System.out.println(result);
    }
}