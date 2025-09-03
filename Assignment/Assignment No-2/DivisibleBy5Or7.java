import java.util.Scanner;
public class DivisibleBy5Or7{
	public static void main(String[] args){
		int num;
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter any number :");
		num = sc.nextInt();
		if(num%5==0 || num%7==0){
			System.out.println("Number is divisible by 5 OR 7");
		}else{
			System.out.println("Number is not divisible by 5 OR 7");
		}

		if(num%5==0){
			if(num%7==0){
				System.out.println("Number is divisible by 7");
			}else{
				System.out.println("Number is not divisible by 7");
			}
			System.out.println("Number is divisible by 5");
		}else{
			System.out.println("Number is not divisible by 7");
		}
}
}