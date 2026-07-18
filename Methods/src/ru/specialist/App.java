package ru.specialist;

//import static java.lang.Math.sqrt;
import static java.lang.Math.*;
import static java.lang.System.out;

import java.math.BigInteger;

class A {
	public int a;
}

public class App {
	
	public static final String DEFAULT_USER_NAME = "Незнакомец";
	
	/*
	 * n! = 1 * 2 * 3 ... (n-1) * n 
	 * 0! = 1
	 * n! = (n-1)! * n
	 * 
	 */
	
	public static int factorialRecursive(int n) {
		if (n == 0) return 1;
		return factorialRecursive(n-1) * n;
	}
	
	public static int factorialIterations(int n) {
		int r = 1;
		for(int i = 1; i <= n; i++)
			r *= i; // r = i*r
		
		return r;
	}
	
	/**
	 * Compute factorial function for integer values (with overflow control)
	 * @throws ArithmethicException in case of overflow
	 * @param n
	 * @return factorial of n
	 */
	public static long factorial(long n) {
		long r = 1;
		for(long i = 1; i <= n; i++)
			r = Math.multiplyExact(r, i);
		
		return r;
	}
	
	public static BigInteger factorialBig(long n) {
		BigInteger r = BigInteger.ONE;
		for(long i = 1; i <= n; i++)
			r = r.multiply(BigInteger.valueOf(i));
		
		return r;
	}
	
	// перегрузка - overloading
	public static double average(int a, int b) {
		double avg = (a + b) / 2d;
		return avg;
	}
	
	public static double average(int a, int b, int c) {
		double avg = (a + b + c) / 3d;
		return avg;
	}
	
	//public static double average(int[] m)
	public static double average(int... m)
	{
		if (m == null || m.length == 0)
			throw new IllegalArgumentException("Array is null or empty");
		
		int summa = 0;
		for(int elem : m)
			summa += elem;
		
		return (double)summa / m.length;
	}
	
	
	
	
	public static void sayHello() {
		//out.printf("Привет, Незнакомец!\n");
		sayHello(DEFAULT_USER_NAME);
	}
	
	public static void sayHello(String name) {
		out.printf("Привет, %s!\n", name);
	}
	
	public static void sayHello(int age) {
		out.printf("Привет, %d!\n", age);
	}
	
	public static void sayHello(String name, int age) {
		//System.out.println("Привет!");
		out.printf("Привет, %s - %d!\n", name, age);
		
		return;
	}
	
	public static int gcd(int k1, int k2) {
		int k3;
		
		while ( (k3 = k1 % k2) != 0 ) {
			k1 = k2;
			k2 = k3;
		}
		
		return k2;
	}
	

	public static void main(String[] args) {
		//App app = new App();
		//app.sayHello();
		
		// static
		App.sayHello("Сергей", 40);
		sayHello("Анна", 20);
		sayHello("Андрей");
		sayHello();
		sayHello(35);
		
		// sin(sqrt(9*M_PI))
		//double r = Math.sin(Math.sqrt(9 * Math.PI));
		double r = sin(sqrt(9 * PI));
		System.out.println(r);
		
		double x = average(10, 11);
		out.println(x);
		
		out.printf("6! = %d\n", factorialRecursive(6));
		out.printf("6! = %d\n", factorialIterations(6));
		//out.printf("12! = %d\n", factorialIterations(12));
		for(int i = 0; i <= 20; i++)
			out.printf("%d! = %d\n", i, factorialIterations(i));
		
		{
			int a = 10; // local in main
			test1(a);   // by value (copy)
			out.printf("main1 a = %d\n", a); // 10
		}
		{
			int a = 10; // local in main
			a = test2(a);   // by value (copy)
			out.printf("main2 a = %d\n", a); // 11
		}
		{
			A obj = new A();
			obj.a = 10;
			test3(obj);   // by value (copy reference)
			out.printf("main3 a = %d\n", obj.a); // 11
		}
		
		x = average(10, 11, 12);
		out.println(x);
		
		//x = average(  new int[] {10, 11, 12, 13, 14, 15}   );
		x = average(  10, 11, 12, 13, 14, 15   );
		out.println(x);
		
		System.out.println( gcd(1071, 462) );
		System.out.println( gcd(462, 1071) );
		
		try {
			//System.out.printf("13! = %d\n", factorial(13));
			for(int i = 0; i <= 30; i++)
				out.printf("%d! = %d\n", i, factorial(i));
		} catch (ArithmeticException ex) {
			System.out.println(ex.getMessage());
		}
		
		for(int i = 0; i <= 100; i++)
			out.printf("%d! = %d\n", i, factorialBig(i));
		
		
		
	}
	
	static void test1(int a) { // local in test1
		a++;
		out.printf("test1 a = %d\n", a); // 11
	}
	
	static int test2(int a) { // local in test1
		a++;
		out.printf("test2 a = %d\n", a); // 11
		return a;
	}
	static void test3(A obj) { // local in test1
		obj.a++;
		out.printf("test3 a = %d\n", obj.a); // 11
	}
}
