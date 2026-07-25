package ru.specialist;

import java.util.Scanner;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class App {
	
	public static String toBinary(byte n) {
		return toBinary(n, 8);
	}
	public static String toBinary(short n) {
		return toBinary(n, 16);
	}
	public static String toBinary(int n) {
		return toBinary(n, 32);
	}
	public static String toBinary(long n) {
		return toBinary(n, 64);
	}
	
	public static String toBinary(long n, int size) {
		char[] bits = new char[size];
		
		for(int i=size-1; i >= 0; i--) {
			bits[i] = ( (n & 1) == 0 ) ? '0' : '1'; // ( (n % 2) == 0 ) ? '0' : '1' 
			n >>= 1; // n = n >> 1;
		}
		
		return new String(bits);
	}

	public static void main(String[] args) {
		
		System.out.println( toBinary(5) ); // 000101
		System.out.println( toBinary(7) ); // 000111
		System.out.println( toBinary(-5) ); 
		System.out.println( toBinary(-7) ); 
		
		short b1 = 5;
		short b2 = -5;
		
		System.out.println( toBinary(b1) ); 
		System.out.println( toBinary(b2) );
		
		// char - UTF16
		String s1 = new String("abc"); // 1
		String s2 = new String("abc"); // 2
		System.out.println(s1 == s2); // false
		String s3 = new String(new char[] { 'a', 'b'});
		System.out.println(s3);
		
		String s4 = "cde \"АБВ\" \n \t \\ \u002F";
		System.out.println(s4);
		
		//String s1 = "abc"; // 1
		//String s2 = "abc"; // 1
		//System.out.println(s1 == s2); // true
		
		String hello = "Привет";
		String name = "Сергей";
		// Привет, Сергей!
		String r = hello + ", " + name + "!";
		
		/*
		 * String - immutable object
		 * "Привет"
		 * "Сергей"
		 * ", "
		 * "!"
		 * "Привет, "
		 * "Привет, Сергей"
		 * "Привет, Сергей!"
		 * 
		 */
		
		System.out.println( r );
		
		System.out.println( r.length() );
		System.out.println( r.charAt(0) );
		System.out.println( r.charAt(r.length() - 1) );
		
		System.out.println( r.contains("Сергей") );
		System.out.println( r.indexOf("Андрей") );
		System.out.println( r.substring(8) );
		System.out.println( r.substring(8,14) );
		//System.out.println( r = r.toUpperCase() );
		System.out.println( r.toUpperCase() );
		System.out.println( r );
		System.out.println( r.trim() );
		System.out.println( r.replace("Сергей", "Андрей") );
		System.out.println( r );
		
		String t1 = new String("Hello"); // new Scanner(System.in).nextLine();  ////"Hello";
		String t2 = "Hello";
		
		// не подходит для сравнения строк
		//System.out.println( t1 == t2 ); // by ref - сравниваются только ссылки (адреса)
		
		System.out.println( t1.equals(t2) ); // by value - сравнение самих строк
		
		int k = 5;
		String ks = String.valueOf( k );
		System.out.println( ks );
		App app = new App();
		String appStr = app.toString(); 
		System.out.println( appStr ); // имяпакета.имякласса@ + app.hashCode()
		
		String as = String.format("%s - %d", new App(), k);
		System.out.println(as);
		
		//Integer.parseInt(as)
		//Double.parseDouble(as)
		
		String test = "This is test";
		System.out.println(test);
		
		String[] words = test.split("\\s"); // Regular Expression: \s
		for(String word : words) System.out.println(word);
		
		StringTokenizer st = new StringTokenizer(test);
		while (st.hasMoreTokens())
			System.out.println(st.nextToken());
		
		// "1 2 3 4 ... 100"
		
		// VERY BAD (fired!!!)
		//String result = "";
		//for(int i = 1; i <= 100; i++)
		//	result += String.valueOf(i) + " ";
		
		/*
		 * "1"
		 * "1 "
		 * "1 2"
		 */
		
		// StringBuffer - thread safe
		StringBuilder sb = new StringBuilder();
		for(int i = 1; i <= 100; i++)
			sb.append(i).append(" ");
		
		String result = sb.toString();
		System.out.println(result);
		
		// Regular expressions
		String phone = "+7 (499) 103-77-67";
		String phonePattern = "^\\+(\\d{1,5})\\s+\\((\\d{3,5})\\)\\s+([1-9]\\d{2}-\\d{2}-\\d{2})$";
		System.out.printf("%s is correct: %s\n", phone, 
				phone.matches(phonePattern) );
		
		Pattern pattern = Pattern.compile(phonePattern);
		Matcher matcher = pattern.matcher(phone);
		if (matcher.find()) {
			for(int i = 0; i <= matcher.groupCount(); i++)
				System.out.printf("\tGroup(%d): %s\n", i, matcher.group(i));
		}
		
		String[] courses = 
			{  "Java Client-Server", "Java 1. Base", "Spring", "Java 2. OOP" };
		
		Pattern p = Pattern.compile("^J.+");
		for(var course : courses)
			if (p.matcher(course).matches())
				System.out.println(course);
			
		
		/*for(var course : courses)
			if (course.matches("^J.+"))
				System.out.println(course);*/
		
		

	}
	
	@Override
	public String toString() {
		return "My Application";
	}

}
