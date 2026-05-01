package oops;

class payment
{ public void processpayment()
	{System.out.println("cash payment");
	
	}
}
class UPI extends payment
{
	@Override
	public void processpayment()
	{
	System.out.println( "payment through UPI");
	}
}   


class Creditcard extends payment
{
	@Override
	public void processpayment()
	{
	System.out.println( "payment through credit card");
	super.processpayment();;
	}
}   







public class MethodOverriding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		UPI Ob= new UPI();
		Ob.processpayment();
		Creditcard Ob1= new Creditcard();
		Ob1.processpayment();
		
		
		

	}

}
