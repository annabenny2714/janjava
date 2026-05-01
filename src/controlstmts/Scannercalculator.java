package controlstmts;

import java.util.Scanner;

public class Scannercalculator {

	public static void main(String[] args) {
		char choice;
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		do
		{
			System.out.println("Enter two numbers:");
			int a=sc.nextInt();
			int b=sc.nextInt();
			System.out.println("Enter your choice +, -,*,/:");
			char c=sc.next().charAt(0);
		switch(c)
		{	
		case '+':System.out.println("Addition ="+(a+b));	
		break;
		case '-':System.out.println("Subtraction ="+(a-b));	
		break;
		case '*':System.out.println("Multiplication ="+(a*b));	
		break;
		case '/': if(b==0) {
			System.out.println("Division by Zero Not Possible");
		}
		else {
			System.out.println("division ="+(a*b));	
		}
			
		break;


		default:System.out.println("Invalid Operations");
		}
			
		System.out.println("Do you want to continue");
		choice = sc.next().charAt(0);
		}while(choice=='Y' || choice=='y');
		
	}

}
