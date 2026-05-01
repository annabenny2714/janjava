package arrayprogram;
import java.util.Scanner;
public class ARRAY2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("enter name");
		 Scanner sc =new Scanner(System.in);
		 String[][] a=new String[2][2];
		 for (int i=0;i<2;i++)
		 { 
			 for(int j=0;j<2;j++)
			 {	 
				 a[i][j]=sc.next();
			 }
				 
				 
				 
		 }
		  
		 for( String[] row :a)
		 { 
			 for(String name: row)
			 { 
				 System.out.println(name+" ");
			 }
			 System.out.println();	 
			 	 
				 
		 }
		
		
		

	}

}
