package Loops;

import java.util.Scanner;

public class ForLoopWithScanner {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("please enter how many numbers you would like");

        int count=scan.nextInt();
        int sum=0;



        for (int i=1; i<=count; i++);

        System.out.println("Please enter a number");

        sum=sum+scan.nextInt();

        System.out.println("Your total sum: "+sum);
    }
}
