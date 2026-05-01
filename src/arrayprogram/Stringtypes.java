package arrayprogram;

public class Stringtypes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1="hello";
		String s2="welcome to Luminar Technolab";
		String s3="Hello";
		
		
		//concat()
		System.out.println(s1.concat(s2));
		System.out.println(2+4+s1+4+3);
		
		
		//equals()
		
		System.out.println(s1.equals(s2));
		System.out.println(s1.equals(s3));
		System.out.println(s1.equalsIgnoreCase(s3));
		
		//contains
		
		System.out.println(s2.contains("Luminar"));
		
		//startswith and endswith()
		 
		System.out.println(s2.startsWith("welcome"));
		System.out.println(s2.startsWith("Technolab"));
		
		
	   //touppercase and tolowercase
		
		System.out.println(s1.toUpperCase());
		System.out.println(s1.toLowerCase());
		
		
		//trim
		

		System.out.println(s3);
		System.out.println(s3.trim());
		
		//length
		System.out.println(s1.length());
		
		//charAt()
		System.out.println(s1.charAt(2));
		
		
		//replace
		
		System.out.println(s2.replace("welcome","hello"));
		
		//substring
		System.out.println(s2.substring(3,10));
		
		
		//toCharArray()
		char[] c=s1.toCharArray();
		for(char v:c)
		{
	        System.out.println(v);
	        
	      
		} 
		
		//split
		
		String[] st=s2.split(" ");
		for(String data :st)
		{
	        System.out.println(data);
		}    
		
	}

}
