package org.example.class3online;

public class E1IfElseStatements {
    public static void main(String[] args) {

        int age = 55;
        boolean isRegistered = false;

        if(age>=18) {
            if(isRegistered) {
                System.out.println("You can go and vote");
            }else {
                System.out.println("You need to register");
            }
        }else {
            System.out.println("You are not eligible to vote");
        }



    }
}
