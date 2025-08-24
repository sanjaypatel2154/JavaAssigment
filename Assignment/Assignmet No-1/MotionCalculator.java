import java.util.Scanner;

public class MotionCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Accept inputs
        System.out.print("Enter initial velocity (u): ");
        double u = sc.nextDouble();

        System.out.print("Enter acceleration (a): ");
        double a = sc.nextDouble();

        System.out.print("Enter time (t): ");
        double t = sc.nextDouble();

        // Calculate final velocity and distance
        double v = u + (a * t);
        double s = (u * t) + (0.5 * a * t * t);

        // Print results
        System.out.println("Final Velocity (v): " + v);
        System.out.println("Distance Travelled (s): " + s);

        sc.close();
    }
}
