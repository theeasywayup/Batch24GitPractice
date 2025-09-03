package org.example.class3online;

public class Conditions2 {
    public static void main(String[] args) {
        // Logical and Operator
        boolean isWeekend=true;
        boolean isGoodWeather=true;
        boolean isFeelingGood=true;
        int age=25;
        String name="Washington";

        if(isWeekend && isFeelingGood && isGoodWeather && age>=18 && name.equalsIgnoreCase("Washington"))   // && means and
            System.out.println("Go outside for dinner and later drink and dance");
        else {
            System.out.println("Stay home and watch something");
        }
    }
}
