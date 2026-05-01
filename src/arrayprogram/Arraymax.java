package arrayprogram;

import java.util.Scanner;

public class Arraymax {

	public static void main(String[] args) {
		int n;
		int max=0;
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the size:");
		n=sc.nextInt();
		int []a=new int[n];
		     
		System.out.println("Enter the numbers:");
		     for(int i=0;i<n;i++)
		     {	 
				a[i]=sc.nextInt();
		     }	
		     
		     for(int i=0;i<n;i++)
		     {	 
				if(a[i]>max)
				{
					max=a[i];
				}
		     }	

		     System.out.println("Largest Element in array:"+max);	     
	}

}
