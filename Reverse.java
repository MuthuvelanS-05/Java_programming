import java.util.Scanner;

public class ReverseTwoNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        int rev1 = 0, rev2 = 0;

        while (num1 > 0) {
            rev1 = rev1 * 10 + num1 % 10;
            num1 = num1 / 10;
        }

        while (num2 > 0) {
            rev2 = rev2 * 10 + num2 % 10;
            num2 = num2 / 10;
        }

        System.out.println("Reverse of first number = " + rev1);
        System.out.println("Reverse of second number = " + rev2);

        sc.close();
    }
}