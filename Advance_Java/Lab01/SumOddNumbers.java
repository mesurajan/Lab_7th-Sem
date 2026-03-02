// Sum of First n Odd Natural Numbers

import java.util.Scanner;

public class SumOddNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of n: ");
        int n = sc.nextInt();

        int sum = 0;
        int number = 1;

        for (int i = 1; i <= n; i++) {
            sum = sum + number;
            number = number + 2;
        }

        System.out.println("Sum of first " + n + " odd numbers is: " + sum);

        sc.close();
    }
}