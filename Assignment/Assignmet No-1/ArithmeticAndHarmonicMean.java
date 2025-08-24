import java.util.Scanner;

public class ArithmeticAndHarmonicMean {
    public static void main(String[] args) {
	float a,b;
	double arithmeticMean,harmonicMean;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number (a): ");
        a = sc.nextFloat();

        System.out.print("Enter second number (b): ");
        b = sc.nextFloat();

        arithmeticMean = (a + b) / 2.0;
        harmonicMean = (a * b) / (a + b);

        System.out.println("Arithmetic Mean: " + arithmeticMean);
        System.out.println("Harmonic Mean: " + harmonicMean);
    }
}
