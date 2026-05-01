package arrayprogram;
import java.util.Scanner;
public class Stringreverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        System.out.println("enter a string");
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        String rev = "";

        for (int i = s.length() - 1; i >= 0; i--) {
            rev = rev + s.charAt(i);
        }

        System.out.println("reverse=" + rev);

        if (s.equals(rev)) {
            System.out.println("paliandrome");
        } else {
            System.out.println("not paliandrome");
        }
    }
	
		
	

	}


