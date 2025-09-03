import java.util.Scanner;

public class MaxMinThreeNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter First Number : ");
        int a = sc.nextInt();
        System.out.print("Enter Second Number : ");
        int b = sc.nextInt();
        System.out.print("Enter Third Number : ");
        int c = sc.nextInt();

        // Using if-else Logic

        int max;
        if ((a > b) && (a > c)) {
            max = a;
        } else if (b > c) {
            max = b;
        } else {
            max = c;
        }

        int min;
        if ((a < b) && (a < c)) {
            min = a;
        } else if (b < c) {
            min = b;
        } else {
            min = c;
        }

        System.out.println("Maximum num is : " + max);
        System.out.println("Minimum number is : " + min);

         max = Math.max(a, Math.max(b, c));
         min = Math.min(a, Math.min(b, c));

        System.out.println("Maximum: " + max);
        System.out.println("Minimum: " + min);

    }
}
