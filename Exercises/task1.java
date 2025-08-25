import java.util.Scanner;

public class task1 {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);

        System.out.println("Finding root(s) of ax^2 + bx + c");
        System.out.print("Enter value of a:");
        double a = reader.nextDouble();
        System.out.print("Enter value of b:");
        double b = reader.nextDouble();
        System.out.print("Enter value of c:");
        double c = reader.nextDouble();

        double delta = Math.pow(b,2) - 4*a*c;
        if (delta > 0){
            double root1 = -(b +  Math.sqrt(delta))/(2*a);
            double root2 = -(b- Math.sqrt(delta))/(2*a);
            System.out.print("The results are: " + root1 + " and " + root2);
        }
        else if (delta == 0){
            double root = -b/2*a;
            System.out.print("The results are: " + root);
        }
        else {
            System.out.print("No real roots");
        }
    }
}