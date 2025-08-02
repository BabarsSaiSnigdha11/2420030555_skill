package MyProject_Day1;

public class string_example {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="hello this is java class";
		String str1="hello";
		String str2="HELLO";
		String str3="hi how are you";
		String str4="hello";
		String str5="1234";
		String str6="Java234";
		String str7="";
		String str9="  hello java  ";
		System.out.println(str.length());
		System.out.println(str1.length());
		System.out.println(str2.length());
		System.out.println(str3.length());
		System.out.println(str4.length());
		System.out.println(str5.length());
		System.out.println(str6.length());
		System.out.println(str7.length());
		System.out.println(str9.length());
		System.out.println(str.toUpperCase());
		System.out.println(str.toLowerCase());
		System.out.println(str.charAt(7));
		System.out.println(str3.charAt(8));
		System.out.println(str1.compareTo(str2));
		System.out.println(str1.compareToIgnoreCase(str2));
		System.out.println(str1.concat(str3));
		System.out.println(str1.contains("hel"));
		System.out.println(str1.contentEquals(str4));
		System.out.println(str1.endsWith("lo"));
		System.out.println(str1.equals(str3));
		System.out.println(str1.indexOf('l'));
		System.out.println(str1.matches("[a-zA-Z]+"));
		System.out.println(str5.matches("\\d+"));
		System.out.println(str7.isEmpty());
		System.out.println(String.join("|",str2,str3,str4));
		System.out.println(str1.lastIndexOf('l'));
		System.out.println(str1.replace('l','p'));
		String str8[]=str3.split("");
		for(String i:str8)
		{
			System.out.println(i);
		}
		
				
		

	}
	

}
