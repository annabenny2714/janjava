package arrayprogram;
import java.util.Scanner;
public class Sumofarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int sum = 0;
		int []ary=new int[6];
	     Scanner sc =new Scanner(System.in);
	     System.out.println("enter the numbers");
	     for(int i=0;i<6;i++)
	     {	 
			ary[i]=sc.nextInt();
			sum=sum+ ary[i];
	    	
	     }	

	     
	     System.out.println("entered numbers");
	     for(int i=0;i<6;i++)
	     {
	    	 System.out.println(ary[i]);
	     }  
	 	
	     System.out.println("sum of array = "+sum);
		

	}

}
