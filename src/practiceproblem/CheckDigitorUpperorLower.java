package practiceproblem;
import java.util.Scanner;

public class CheckDigitorUpperorLower {
	

	public static void main(String[] args) {
		
		char value;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any value:");
		value = sc.next().charAt(0);
		System.out.println(value);
		if(value>= 48 && value<=57)
		{
			System.out.println("It is a digit");
		}
		else if (value>=65 && value<=90)
		{
			System.out.println("Uppercase");
		}
		else if(value>=97 && value<=122)
		{
			System.out.println("Lowercase");
		}
		

	}

}
