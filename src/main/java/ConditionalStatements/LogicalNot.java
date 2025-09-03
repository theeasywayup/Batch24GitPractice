package ConditionalStatements;

public class LogicalNot {
    public static void main(String[] args) {


        boolean a = true;
        boolean b = false;

        System.out.println(!a);
        System.out.println(!b);

        boolean study=true;

        if (!study){ // actually true but with ! it becomes false
            System.out.println("I am not going to like Java");
        }else {
            System.out.println("I am going to like Java");
        }

    }
}
