import java.util.Scanner;

public class IncomeTaxCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your annual basic salary: ");
        double salary = sc.nextDouble();
        double tax = 0;


        if(salary < 150000) {
            tax = 0;
        } else if(salary <= 300000) {
            tax = 0.20 * salary; 
        } else {
            tax = 0.30 * salary;
        }

        System.out.println("Income Tax to be paid:" + tax);

        sc.close();
    }
}
