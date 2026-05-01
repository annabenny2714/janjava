package arrayprogram;

import java.util.Scanner;

public class Arraybasics {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] ar=new int[4];
		 
		
		Scanner sc= new Scanner(System.in);
		System.out.println("enter numbers");
		
		for(int i=0;i<4;i++)
		{	
		
		   ar[i]=sc.nextInt();
		
		}
		
		
        System.out.println("entered numbers");
		
		for(int i=0;i<4;i++)
		{	
          System.out.println(ar[i]);
          
		}  
	}

}
