package oops;
 
class phone
{  protected int a;
	public void call()
	{
		System.out.println("call method");
	    
	}
}

class Samsung extends phone
{
	public void samsungmthd()
	{
		System.out.println("samsungmethod");
		
	}
	
}

class Iphone extends phone
{  
	public void iphonemthd()
	{
		System.out.println("Iphone method");
	}
}



public class HierarchialInheritance  {

	public static void main(String[] args) {
		// TODO Auto-generated method stub	
  
	Samsung ob=new Samsung();
	ob.call();
	ob.samsungmthd();
	
	
    Iphone ob1=new Iphone();
    
            ob1.call();
            ob1.iphonemthd();
            
            
	}

}
