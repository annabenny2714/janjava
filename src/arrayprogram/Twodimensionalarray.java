package arrayprogram;
import java.util.Scanner;
public class Twodimensionalarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("enter numbers");
		 Scanner sc =new Scanner(System.in);
		 int[][] a=new int[3][2];
		 for (int i=0;i<3;i++)
		 { 
			 for(int j=0;j<2;j++)
			 {	 
				 a[i][j]=sc.nextInt();
			 }
				 
				 
				 
		 }
		 
		 for( int[] st:a)
		 { 
			 for(int v: st)
			 { 
				 System.out.println(v+" ");
			 }
			 System.out.println();	 
			 	 
				 
		 }
		 
		 
		 
		 
		 
		 
		 
		
		// for (int i=0;i<3;i++)
		 { 
		//	 for(int j=0;j<2;j++)
			 {	 
		//		 System.out.print(a[i][j]+" ");
			 }
		//	 System.out.println();
		 }
	}

}
