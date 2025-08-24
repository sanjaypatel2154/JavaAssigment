import java.util.Scanner;

public class DistanceBetweenPoints {
    public static void main(String[] args) {
        double x1, y1, x2, y2, distance;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x1: ");
        x1 = sc.nextDouble();

        System.out.print("Enter y1: ");
        y1 = sc.nextDouble();

        System.out.print("Enter x2: ");
        x2 = sc.nextDouble();

        System.out.print("Enter y2: ");
        y2 = sc.nextDouble();

        distance = Math.sqrt((x2 - x1) * (x2 - x1) + (y2 - y1) * (y2 - y1));

        System.out.println("Distance between points = " + distance);
    }
}
