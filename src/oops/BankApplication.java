package oops;
import java.util.Scanner;

interface Bank
{
	public void Accountdetails();
	public void balance();
	public void withdraw();
	public void deposit();
}


class SBI implements Bank
{  String name;
    int accountno;
    double bal = 5000000;
    int amt;
    Scanner sc = new Scanner(System.in);

	@Override
	public void Accountdetails() {
		System.out.println("Enter Name:");
		name = sc.nextLine();
		System.out.println("Enter account number:");
		accountno = sc.nextInt();
		System.out.println("Enter balance:");
		bal= sc.nextDouble();
		
	}

	@Override
	public void balance() {
		System.out.println("balance="+bal);
		bal = sc.nextDouble();
		
	}

	@Override
	public void withdraw() {
		System.out.println("Enter amount to withdraw :");
		int Withdraw = sc.nextInt();
		if(Withdraw > bal)
		{
			System.out.println("Insufficient balance");
		}
		else
		{
			bal=bal-Withdraw;
		}
		System.out.println("Success");
		System.out.println("your final balance="+bal);
	}

	@Override
	public void deposit() {
		System.out.println("Enter amount to deposit:");
		int DA = sc.nextInt ();
		bal=bal + DA;
		System.out.println("your final balance="+bal);
	}
	}
	



public class BankApplication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		SBI ob = new SBI();
		Scanner sc =new Scanner(System.in);

        System.out.println("Enter your operation: ");
        System.out.println("Enter Name:");
       
        int ch = sc.nextInt();

        switch (ch) {

            case 1:
                ob.Accountdetails();
                break;

            case 2:
                ob.balance();
                break;

            case 3:
                ob.withdraw();
                break;

            case 4:
                ob.deposit();
                break;

            default:
                System.out.println("Invalid choice");
        }
    }

		

	}


