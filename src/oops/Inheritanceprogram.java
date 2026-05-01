package oops;

class Member
{ 
	String name;
	int age;
	long phoneno;
	String address;
	int salary;
	public void printDetails()
	{
		System.out.println("name"+name);
		System.out.println("age"+age);
		System.out.println("phoneno"+phoneno);
		System.out.println("address"+address);
		System.out.println("salary"+salary);
	}	
}

class Employee extends Member
{
	public void employeemthd ()
	{
		System.out.println("Employeemethod");
	}
}	
	
class Manager extends Member
{
	
		{
			System.out.println("Specialization");
		}	

}
public class Inheritanceprogram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		
	  Employee emp=new Employee();
		emp.name="Anna";
		emp.age=22;
		emp.phoneno=988995670;
		emp.address="kurugattu h";
		emp.salary=400000;
		
	    
		Manager mang=new Manager();
		mang.name="Betsy";
		mang.age=26;
		mang.phoneno=988995670;
		mang.address="kurugattu h";
		mang.salary=600000;
		
	          emp.printDetails();
	          mang.printDetails();
		}

	}


