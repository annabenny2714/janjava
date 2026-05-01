package oops;

class person
{
	String Name;
	int age;
	
      
     

}
class student extends person
{  int stud;
	public void persondetails()
    {System.out.println("name="+Name);
    System.out.println("age="+age);
    System.out.println("studentid="+stud);
}
}	


public class PersonMethodOverriding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
student ob= new student();
ob.stud =102;
ob.age= 22;		
ob.Name="Anna";
ob.persondetails();
	}

}
