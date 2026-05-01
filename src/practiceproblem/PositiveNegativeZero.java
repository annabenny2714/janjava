package practiceproblem;
import java.util.Scanner;
public class PositiveNegativeZero {
	
	public static void main(String[] args) {
		
		char choice;
		int n;
		int positivecount=0;
		int negativecount=0;
		int zerocount=0;
		Scanner sc = new Scanner(System.in);
		
		do
		{
			System.out.println("Enter number:");
			n = sc.nextInt();
			
			if(n>0)
			{
				positivecount=positivecount+1;
			}
			
			else if(n<0)
			{
				negativecount=negativecount+1;
			}
			else
			{
				zerocount=zerocount+1;
			}
			
			System.out.println("Do you want to continue");
			choice = sc.next().charAt(0);
			
			
		}while(choice=='Y' || choice=='y');
		
		
		System.out.println("Positive Number Count="+positivecount);
		System.out.println("Negative Number Count ="+negativecount);
		System.out.println("Zero Count ="+zerocount);
		
		
		
		
	}
	

}
