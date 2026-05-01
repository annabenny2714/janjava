package practiceproblem;

import java.util.Scanner;


public class OddEvenSum {

	public static void main(String[] args) {
		
		int n,a,evensum =0, oddsum =0;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("How many numbers?:");
		n = sc.nextInt();
		System.out.println("Enter the numbers:");
		for(int i = 1;i<=n;i++)
		{
			
			a = sc.nextInt();
			if(a%2 ==0)
			{
				evensum = evensum+a;
			}
			else
			{
				oddsum = oddsum+a;
			}
			
			
		}
		
		System.out.println("Even Sum="+evensum);
		
		System.out.println("Odd Sum="+oddsum);
		

	}

}
