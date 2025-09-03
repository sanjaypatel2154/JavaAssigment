import java.util.Scanner;
public class CheckNumIsPositiveNegative{
	public static void main(String[] args){
		int num;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter any number :");
		num = sc.nextInt();
		if(num>0){
			System.out.println("Given Number is Positive");
		}else{
			System.out.println("Givem number is Negative");
		}
	}
}