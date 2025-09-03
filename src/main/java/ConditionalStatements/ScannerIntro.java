package ConditionalStatements;

import java.util.Scanner;

public class ScannerIntro {
    public static void main(String[] args) {


        //create Scanner
        Scanner input = new Scanner(System.in);

        //prompt user to enter their full name
        System.out.println("Please enter your full name");

        //read user input
        String fullName = input.nextLine();

        //print captured value
        System.out.println("Your name is "+fullName);

        System.out.println("Please enter your age");
        int age = input.nextInt();

        System.out.println("Your age is "+age);

        System.out.println("Which school you are currently study?");
        String schoolName = input.next();


        System.out.println("Please enter your grade");
        char grade = input.next().charAt(0);

        System.out.println("Your are studying at "+ schoolName + " and your grade is "+grade);

        System.out.println("Are you enjoying classes at "+schoolName+". Please enter true/false");
        boolean enjoying = input.nextBoolean();
        System.out.println("I am enjoying classes at "+schoolName+ " : "+enjoying);

        input.close();







    }
}
