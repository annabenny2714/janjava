package controlstmts;

public class Calculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	int a=10,b=30;	
		char op= '+';
	switch(op)
	{	
	case '+':System.out.println("Addition ="+(a+b));	
	
	break;
	case '-':System.out.println("Subtraction ="+(a-b));	
	break;
	case '*':System.out.println("Multiplication ="+(a*b));	
	break;
	case '/':System.out.println("division ="+(a*b));	
	break;


	default:System.out.println("Invalid Operations");
	}
		
	}

}