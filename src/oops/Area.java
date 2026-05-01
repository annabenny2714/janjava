package oops;

class shape
{
	public void area()
	{
		System.out.println("Areamthod");
	}	
}
class Rectangle extends shape
{
   int length;
   int breadth;
	
	
   @Override  
	public void area()
	
	{
	
		
		System.out.println("Rectangle method");
		
	}
	
}

class Circle extends shape
{    @Override  
	public void area()
	{
		System.out.println("Circle method");
		
	}
	
}



public class Area {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	Rectangle rec =new Rectangle ();
	rec.area();
			
	}	
		
		

	}


