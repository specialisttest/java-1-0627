package ru.specialist;

public class App {

	public static void main(String[] args) {
		int n = -10;
		
		if ( n > 0 ) {
			System.out.println("n больше 0");
			System.out.println("n > 0");
		} else 
			if (n > -100)
				System.out.println("n больше -100, но не больше 0");
			else
				System.out.println("n НЕ больше 0");
		
		int a = 1;
		/*String s;
		if (a != 0)
			s = "не ноль";
		else
			s = "ноль";
			*/
		
		String s = (a != 0) ? "не ноль" : "ноль";
		
		System.out.println(s);
		
		String userName = "Сергей"; 
				// ""
				//"Сергей";
		
		/*if (userName != null && !userName.isEmpty())
			System.out.println( userName.toUpperCase() );
		else
			System.out.println( "<no name>".toUpperCase() );*/
		
		//System.out.println ( 
		//		(userName != null && !userName.isEmpty()) ? userName.toUpperCase() : "<no name>".toUpperCase()  );
		userName = (userName != null) ? userName : "<no name>"; // after userName != null !!
		
		System.out.println (userName.toUpperCase());
		
		
		int k = -1;
		
		// Классический switch
		switch ( k ) {
			//case -1:
			//case 1:
			case -1, 1: 
				System.out.println("один");
				break; // return
			case 1+1:
				System.out.println("два");
				break;
			case 3:
				System.out.println("три");
				break;
			default:
				System.out.println("много");
		}
		
		
		/*String r;
		switch (k) {
			case -1, 1	: r = "один"; break;
			case 2		: r = "два"; break;
			case 3		: r = "три"; break;
			default		: r = "много"; break;
		
		}
		System.out.println(r);*/
		
		
		
		// since Java 12 Switch expression
		String r = switch (k) {
			case -1, 1	-> "один";
			case 2		-> "два";
			case 3		-> "три";		
			default		-> "много";		
		};
		
		System.out.println(r);
		
			
			
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
