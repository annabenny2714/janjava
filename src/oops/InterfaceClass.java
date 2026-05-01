package oops;

interface Pet
{
	public void animalsound();
}


class duck implements Pet
{

	@Override
	public void animalsound() {
		System.out.println("duck sound quack quack");
		
	}
	
}

class Cat implements Pet
{ 
	 @Override

public void animalsound() {
	 System.out.println("Cat sound meow meow");
		
	 }
}
public class InterfaceClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    Cat ob = new  Cat();
	duck ob1= new duck();
	ob.animalsound();	
	ob1.animalsound();

	}

}

