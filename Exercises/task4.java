import java.util.Scanner;

public class task4 {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        while (true) {
            int point = 0;
            for (int i = 1; i <= 10; i++) {
                int luku = (int) (Math.random() * 10) + 1;
                int luku1 = (int) (Math.random() * 10) + 1;

                System.out.print(luku + " x " + luku1 + " = ");
                int result = Integer.parseInt(reader.nextLine());

                int luku2 = luku * luku1;

                if (result == luku2) {
                    System.out.println("Correctly");
                    point = point + 1;
                    System.out.println("You get " + point + " point");
                } else {
                    System.out.println("Wrong");
                    System.out.println("You still get " + point + " point");
                }
            }
            if (point == 10) {
                System.out.println("CONGRATULATION! You are mastering the multiplication table.");
                break;
            }
            else {
                System.out.println("Try again another set");
            }
        }
    }
}