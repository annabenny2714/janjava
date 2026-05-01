package practiceproblem;

import java.util.Scanner;
public class MultiplicationTable {

	public static void main(String[] args) {
	
		int n;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any Number:");
		n=sc.nextInt();
		
		System.out.println("Multiplication Table of"+n);
		
		for(int i=1;i<=10;i++)
		{
			System.out.println(n +"*"+i + "=" +n*i);
		
		}
	}

}
