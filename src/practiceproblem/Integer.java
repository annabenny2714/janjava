package practiceproblem;
import java.util.Scanner;
public class Integer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number=");
		n=sc.nextInt();
		boolean isPrime=true;
		
		
		if(n<=1)
		{	
		    isPrime=false;
		}
		else
		{	
		for(int i=2;i<n;i++)
		{ 
			if(n %i==0)
			{	 
				isPrime=false;
				break;
			}
		}
		}
		if (isPrime)
		{	 
			System.out.println("prime number");
	    }
		else
		{	 
			System.out.println("not a prime number");
	    }	
	}

}
