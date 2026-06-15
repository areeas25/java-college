//program to check if the written number is prime or not.
//program to print prime numbers between 58 and 179 using method.
//program to count prime number between given range using method and scanner.
import java.util.Scanner;
public class classwork {
	
	static String prime(int n) {
		
		
		for(int i = 2; i < n/2; i++) {
			if(n%i == 0) {
				return "The given number is not a prime number.";
			}
		}
		return "The given number is a prime number.";
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int n = sc.nextInt();
		sc.close();
		String pr = prime(n);
		System.out.println(" "+pr);
	}
}
