import java.util.Scanner;

public class TemperatureConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter temperature in Fahrenheit (F): ");
        double fahrenheit = sc.nextDouble();
        double celsius = (fahrenheit - 32) * 5 / 9;
        double kelvin = celsius + 273.15;

        System.out.println("Temperature in Celsius (C): " + celsius);
        System.out.println("Temperature in Kelvin (K): " + kelvin);

    }
}
