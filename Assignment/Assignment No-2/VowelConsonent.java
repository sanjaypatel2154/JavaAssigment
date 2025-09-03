import java.util.Scanner;

public class VowelConsonent{
	public static void main(String[] args){
		char ch;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any character :");
		ch = sc.next().charAt(0);
		if(ch >= 'a' && ch <= 'z'){
			if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
				System.out.println("Vowel");
			}else{
				System.out.println("Consonent");
			}
		}else{
			System.out.println("Ente vailid character");
		}
 }
}