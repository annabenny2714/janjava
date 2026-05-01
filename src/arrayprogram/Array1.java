package arrayprogram;
import java.util.Scanner;
public class Array1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
     int []ary=new int[6];
     Scanner sc =new Scanner(System.in);
     System.out.println("enter the numbers");
     for(int i=0;i<6;i++)
     {	 
		ary[i]=sc.nextInt();
     }	

     
     System.out.println("entered numbers");
     for(int i=0;i<6;i++)
     {
       
        
     }  
     // for each loop   
     for(int v: ary)  
     {	 
        System.out.println(v); 
        
     }  
      
     
	}

}
