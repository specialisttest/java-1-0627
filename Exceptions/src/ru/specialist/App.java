package ru.specialist;

import java.io.Closeable;

class DBConnection implements Closeable {
	
	public DBConnection() {
		System.out.println("Open connection");
	}
	
	public void execute() {
		System.out.println("execute query");
	}
	
	public void close()
	{
		System.out.println("Close connection");
	}
}

public class App {
	
	static void test(String s1, String s2) /*throws Exception*/ {
		
		try {
			int n1 = Integer.parseInt(s1); // [0..100]
			int n2 = Integer.parseInt(s2);
			
			if (n1 < 0 || n1 > 100)
				throw new IllegalArgumentException("n1 out of [0..100]"); // uncontrolled
				//throw new Exception("n1 out of [0..100]"); // controlled
			
			int n = n1 / n2;
			
			System.out.println(n);
		}
		catch(NumberFormatException ex) {
			System.out.println("Не число");
		}		
		/*catch(Exception ex) { // не следует обычно ловить все исключения	
			//System.out.println("Ошибка");
			//System.out.println(ex.getMessage());
			//ex.printStackTrace( System.out );
			ex.printStackTrace( System.err );
		}*/
		finally {
			System.out.println("finally");
		}
		
		
		System.out.println("продолжение работы test");
	}

	public static void main(String[] args) /*throws Exception*/ {
		
		try {
			test("23", "4");
		}
		/*catch(ArithmeticException ex) {
			System.out.println("Деление на ноль");
		}*/
		catch(ArithmeticException | NumberFormatException ex) {
			System.out.println(ex.getMessage());
		}
		
		
		System.out.println("продолжение работы main");
		
		/*var db = new DBConnection();
		try {
			db.execute();	
		}
		finally {
			db.close();
		}*/
		
		try(var db = new DBConnection()) {
			db.execute();	
		} // db.close();
		
		try
		{
			int k = Integer.MAX_VALUE;
			System.out.println(k);
			//k++; //k = k + 1;
			//int r = k * 2;
			//Math.addExact(a, b)
			//Math.multiplyExact(a, b)
			//Math.subtractExact(k, k)
			//Math.divideExact(k, k)
			int r = Math.multiplyExact(k, 2);
			System.out.println(r);
		}
		catch(ArithmeticException ex) {
			System.out.println(ex.getMessage());
		}
		
		
		
		
		

	}

}
