import java.util.Scanner;

public class task2 {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);

        System.out.print("Enter binary num: ");
        String num = reader.nextLine();

        int decimal = 0;

        for (int i = 0; i<num.length(); i++){
            char bit = num.charAt(i);
            int d = bit - '0';
            decimal = decimal * 2 + d;
        }
    System.out.println("Decimal: " + decimal);
    }
}