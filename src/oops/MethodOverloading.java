package oops;

public class MethodOverloading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		MethodOverloading ob=new MethodOverloading();
		ob.add(30, 60);
	    ob.add(20, 10, 40);
		ob.add(20, 3.5);
		ob.add(5.5, 10);
		
		

	}
	public void add(int a,int b)
	{
		int c=a+b;
		System.out.println(c);
	}
	
	public void add(int a,int b,int c)
	{
		int add=a+b+c;
		System.out.println("add="+add);
	}
	public void add(int a,double b)
	{
		double c=a+b;
		System.out.println(c);
	}
	public void add(double a,int b)
	{
		double c=a+b;
		System.out.println(c);
	}
	
	
}
