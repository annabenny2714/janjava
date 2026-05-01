package practiceproblem;
import java.util.Scanner;
public class ArmStrong {

	public static void main(String[] args) {
		int n;
		int sum  = 0,rem;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number:");
		n = sc.nextInt();
		int originalnumber = n;
		
		while(n>0)
		{
			rem =  n%10; // 153 -> 3
			
			sum= sum+(rem*rem*rem);
			n=n/10;
		}
		
		if(sum== originalnumber)
		{
			System.out.println("It's armstrong");
		}
		else
		{
			System.out.println("It's not armstrong");
		}
		
		

	}

}
