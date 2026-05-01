package practiceproblem;
import java.util.Scanner;
public class Average {

	public static void main(String[] args) {
	int n,a;
	float avg;
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter how many numbers:");
	n=sc.nextInt();
	System.out.println("Enter numbers:");
	int sum=0;
	for(int i =1;i<=n;i++)
	{
		
		a=sc.nextInt();
		sum=sum+a;
		
	  
	}
	avg = (float) sum/n;
	System.out.println("Average="+avg);
	
	}

}
