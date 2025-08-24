import java.util.Scanner;

public class EmployeeSalarySlip {
    public static void main(String[] args) {
        int Id;
        double basicSalary, hra, da, tax, totalSalary;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee ID: ");
        Id = sc.nextInt();

        System.out.print("Enter Basic Salary: ");
        basicSalary = sc.nextDouble();

  	System.out.print("Enter House Rent (%): ");
        hra = sc.nextDouble();

 	System.out.print("Enter Dearness Allowance (%): ");
        da = sc.nextDouble();

  	System.out.print("Enter Tax (%): ");
        tax = sc.nextDouble();

	

        totalSalary = basicSalary + ( (hra + da - tax) / 100);

 
        System.out.println("\n--- Salary Details ---");
        System.out.println("Employee ID: " +Id);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("HRA : " + hra);
        System.out.println("DA : " + da);
        System.out.println("Professional Tax : " + tax);
        System.out.println("Take Home Salary: " + totalSalary);

    }
}
