import java.util.Scanner;
public class DivisbleBy5And7{
	public static void main(String[] args){
		int num;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter any number :");
		num = sc.nextInt();
		if(num%5==0 && num%7==0){
			System.out.println("Number is divisible by Both 5 & 7");
		}else if(num%5==0){
			System.out.println("Number is divisible by 5");
		}else if(num%7==0){
			System.out.println("Number is divisible by 7");
		}
}
}