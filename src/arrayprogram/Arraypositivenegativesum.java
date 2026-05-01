package arrayprogram;
import java.util.Scanner;
public class Arraypositivenegativesum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n,i;
		int positivecount=0;
		int negativecount=0;
		int zerocount=0;
		int []ary=new int[4];
	     Scanner sc =new Scanner(System.in);
	     System.out.println("enter the numbers");
	     for(i=0;i<4;i++)
	     {	 
			ary[i]=sc.nextInt();
			
	     }
	     for(i=0;i<4;i++)
	     { 
	    	 if(ary[i]>0)
		
				positivecount=positivecount+1;
	     
			
			else if(ary[i]<0)
			{
				negativecount=negativecount+1;
			}
			else
			{
				zerocount=zerocount+1;
			}
	     }
	     
	 	System.out.println("Positive Number Count="+positivecount);
		System.out.println("Negative Number Count ="+negativecount);
		System.out.println("Zero Count ="+zerocount);

	}

}
