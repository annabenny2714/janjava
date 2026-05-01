package practiceproblem;

import java.util.Scanner;

public class Reverse {

	public static void main(String[] args) {
		
		int n , reverse = 0 , rem;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter any number:");
		n=sc.nextInt();
		
		while(n>0)
		{
			
			rem=n%10;
			reverse = reverse * 10 + rem;
			n=n/10;
			
			
		}
		
		System.out.println("Reversed number:"+reverse);
	

	}

}
