package arrayprogram;

public class Practicearray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s1="java language is platform independent";
		String s2="java 3.0";
		String s3="Hello world";
		String s4="Hello";
		String s5="hello";
		String s6="hello welcome to luminar";
		
		//1
		System.out.println(s1.endsWith("language"));
		
	    //2
		
		System.out.println(s1.replace(" ", "").length());
		//3
		
		System.out.println(s2.replace(" "," Tutorial "));
		
	     //4
		String s7="Testing Training center";
		String[]st=s7.split(" ");
		for(int i=st.length - 1;i>=0;i--)
		{  
			System.out.println(st[i]+" ");
		}
	     
		//5
		System.out.println(s3.replace("Hello","hai"));
		 
		
		
		//8
		
		
		//9
		System.out.println(s4.equals(s5));
		
		
		
		//10
		System.out.println(s6.length());
		

	}

}
