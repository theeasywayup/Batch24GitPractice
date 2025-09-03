package Loops;

public class EnhancedForLoop {
    public static void main(String[] args) {

        int [] ages = {10,25,30,58,65,25};

        /* for (int i = 0: i < ages.length : i++) {
        System.out.println(ages[i]);
        }*/

        for(int age:ages){
            System.out.println(age);
        }
    }
}
