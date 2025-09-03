package org.example.class3online;

public class ConditionsLogicalOpAnd {
    public static void main(String[] args) {


        // Logical and Operator
        boolean isWeekend=true;
        boolean isGoodWeather=true;
        boolean isFeelingGood=true;
        int age=25;

        if(isWeekend && isFeelingGood && isGoodWeather && age>=18)   // && means and
            System.out.println("Go outside for dinner");
        else {
            System.out.println("Stay home and watch something");
        }
    }
}
