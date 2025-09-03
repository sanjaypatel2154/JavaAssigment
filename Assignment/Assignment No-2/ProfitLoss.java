import java.util.Scanner;
public class ProfitLoss{
	public static void main(String[] args){
		int cp,sp;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Cost Price :");
		cp = sc.nextInt();
		System.out.print("Enter Selling Price :");
		sp = sc.nextInt();
		if(sp>cp){
			System.out.println("Make Profit");
		}else{
			System.out.println("Make Loss");
		}
 }
}