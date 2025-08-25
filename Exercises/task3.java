import java.util.Scanner;

public class task3 {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);

        System.out.print("Enter start number:");
        int start = reader.nextInt();
        System.out.print("Enter end number:");
        int end = reader.nextInt();

        System.out.print("Prime number: ");

        if (start > end || start < 1) {
            System.out.println("Invalid input");
        } else {
            for (int i = start; i <= end; i++) {
                int g;
                for (g = 2; g < i; g++) {
                    if (i % g == 0) {
                        break;
                    }
                }
                if (g >= i) {
                    System.out.print(i + " ");
                }
            }
        }
    }
}


