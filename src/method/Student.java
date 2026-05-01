package method;

public class Student {
	int age;
	String name;
	
	
	public Student(int age, String name)
	{ 
		this.age=age;
		this.name=name;		
	}
	
	public void display()
	{
		System.out.println("age"+age);
		System.out.println("name"+name);
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Student stud=new Student(22,"Anna");
		stud.display();
		Student stud2=new Student(26,"Betsy");
		stud2.display();
		Student stud3=new Student(21,"Acquinah");
		stud3.display();
	}

}
