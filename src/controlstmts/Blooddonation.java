package controlstmts;

public class Blooddonation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int age=19,weight=56;
		if(age >=18)
		{
		   if(weight>=50) 
		   {
		       System.out.println("Eligible for donation");
		   }    
		   else
		   {    
		       System.out.println("Not Eligible: you are underweightfor donation");
		   }
		  
		
	}
		
		   else
		   {
			   System.out.println("Not Eligible: you are not over 18 for donation");
		   }

}
}
