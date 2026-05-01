package oops;

class Animal
{
	public void animalmthd()
	{
		System.out.println("Animals");
	}
}

class Dog extends Animal
{
	public void dogmthd()
	{
		System.out.println("Dog");
	}
}

class puppy extends Dog
{
	public void puppymthd()
	{
		System.out.println("puppy");
	}
}



public class MultilevelInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		puppy ob =new puppy();
		ob.animalmthd();
		ob.dogmthd();
		ob.puppymthd();

	}

}
