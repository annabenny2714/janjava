package oops;

abstract class bike
{
	abstract public void speedlimit();
	public void bikeclr()
	{
	 System.out.println("black");	}
}
	
class Honda extends bike
{ 
	@Override

	public void speedlimit() {
     
		System.out.println("speed limit of Honda");

	}
    public void hondamthd()
    {
      System.out.println("Honda");
    } 
}

 class Pulsor extends bike
    { 
    	@Override

    	public void speedlimit() {
         
    		System.out.println(" pulsor speedlimit");

    	}

    }

public class AbstractClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Honda ob= new Honda();
		ob.bikeclr();
		ob.speedlimit();
		ob.hondamthd();

	}

}

	

