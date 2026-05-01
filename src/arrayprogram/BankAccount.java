package arrayprogram;

import method.Student;

public class BankAccount {
	int accountnumber;
	String Holdername;
	int balance;
	
	
	public BankAccount(int accountnumber, String Holdername,int balance)
	{ 
		this.accountnumber=accountnumber;
		this.Holdername=Holdername;	
		this.balance=balance;		
	}
	
	public void display()
	{
		System.out.println("accountnumber"+accountnumber);
		System.out.println("Holdername"+Holdername);
		System.out.println("balance"+balance);
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		BankAccount bank=new BankAccount(123444756,"Anna",1000000);
		bank.display();
		BankAccount bank2=new BankAccount(124454456,"Acquinah",2000000);
		bank2.display();
		BankAccount bank3=new BankAccount(1233454456,"Betsy",3000000);
		bank3.display();

	}

}
