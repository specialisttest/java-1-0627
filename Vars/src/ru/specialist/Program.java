package ru.specialist;

// auto import
// import java.lang.*;

import java.util.Date;
import java.util.Arrays;

import java.util.ArrayList;

import ru.specialist.stuff.Person;

//not recommended
//import java.util.*; 
//import java.sql.*; 

import java.io.BufferedReader;

class Борщ {
	
}

/**
 * Main program class
 * 
 * @author Sergey
 * @since 1.0
 */
public class Program {
	
	static int A;
	
	
	/**
	 * Program entry point
	 * 
	 * @param args command line parameters
	 */
	public static void main(String[] args) {
		{
			// java way
			
			// Camel notaion variables, method, parameters, fields
			int counter;
			int userCounter; // camel notaion
			String userPreffredColor; // camel notaion
			
			// Названия типов данных - Class, Interface, Enum (pascal notaion)
			// System, String, Program, App, DataAccess
			
			// packages
			//ru.specialist.webui
			
			// константы
			// Math.PI
			// DEFAULT_COLOR
			
			
			
			
			// допустимые идентификаторы
			int Counter;
			int UserCounter;
			int User_Counter;
			int user_counter;
			int counter123;
			//int 123c;
			int counter$;
			//int int;
			int Int; // bad
			int $int;
			int _int;
			
			boolean да;
			
			
			
			
			
			
			
			
	
			java.util.Date now;
			Date now2; // java.util.Date
	
			java.sql.Date now3;
	
			BufferedReader reader;
			//Arrays.asList(null)
	
			System.out.println("Hello world" /* текст в консоль */  );
	
			//java.lang.String s = "abc";
	
			String s = "abc";
	
			Program app;
	
			
			// блочный составной оператор
			{
				//ru.specialist.stuff.Person p;
				Person p;
				int x;
				Integer k;
			}
			
			// строчный комментарий
			
			/*
			  
			 // строчный комментарий
			  
			 блочный комментарий 
			  
			 */
			
			String userName = "abc";
			int color = 345;
			//int row = "abc"; // error
			//int column = 2.5;// error
			
			int x = 5;
			
			int c = 6, d;
			
			var q = "abc"; // String q = "abc"
			var t = 5; 	   // int t = 5;
			var y = 10L;   // long y = 10L;
			var p = 2.5;   // double p = 2.5;
			
			
			int a; // заполняется 0 байтами (jvm в runtime)
			
			a = 100 + 3;
			
			System.out.println( a );
			
			a = color + 2; 
			
			System.out.println( a ); // 347
			
			//a = a + 2;
			a += 2;
			
			System.out.println( a ); // 349
			
			System.out.println( A ); // 0
			
			//Борщ борщ = new Борщ();
			var борщ = new Борщ();
			
			String s1 = null;
			Program p1 = null;
			
			//java.lang
			
			//byte    Byte
			//short   Short
			//int     Integer
			//long    Long
			//boolean Boolean
			//float   Float
			//double  Double
			//char    Character
			
			int i1 = 7;
			Integer i2 = i1; // boxing
			int i3 = i2;     //unboxing
			
			Object o1 = new Program();
			o1 = "abc";
			o1 = 7.5; // boxing double(7.5) -> Double(7.5) -> object
			
			ArrayList<String> names = new ArrayList<String>();
			
			names.add("Sergey");
			names.add("Andrey");
			
			ArrayList<Integer> ints = new ArrayList<Integer>();
			
			int j = 0b0101;
			
			System.out.println( j );
			
			//  * / % + -  byte short int long
			//  * / + - float double
			j = (1 + 5) * 2; // 12
			
			long l = 10_000_000_000L; // int -> long
			System.out.println(l);
			int ii = (int)l;
			System.out.println( ii );
			
			int one = 1;
			
			long max_integer = Integer.MAX_VALUE + (long)one;
			System.out.println( max_integer );
			
			double d1 = 2.5;
			float f = 1.5f;
			double d2 = f;
			double d3 = 2.5e-6;
			System.out.printf("%.8f\n", d3);

		}
		{
			char ch = 'A';
			char ch2 = '\t';
			char ch3 = '\u003E'; // utf-16
			System.out.println( ch3 );
		}
		
		{
			
			int a = 5;
			int b = 2;
			double c = (double)a / b;
			//           5=>5.0
			
			System.out.println(c);
		}
		{
			int a = 10;
			
			//int b = a += 1;
			//a = a + 1;
			//a += 1;
			//a++; // postfix (suffix)
			//++a; //prefix
			
			int b = a++;
			
			System.out.println(a);
			System.out.println(b);
			
		}
		
		{
			boolean a = true;
			boolean b = false;
			
			// ЛОГИЧЕСКОЕ И
			boolean c = a && b; // true только когда оба a и b тоже true
			
			// ЛОГИЧЕСКОЕ ИЛИ
			c = a || b; // true если хотя бы один из a или b true
			
			// ЛОГИЧЕСКОЕ ОТРИЦАНИЕ (ЛОГИЧЕСКОЕ НЕ)
			c = !a;
			
			// ПРИОРИТЕТЫ ! && ||
			
			c = a && !b; // сначала !b потом &&
			
			c = !(a || b); // a||b потом !   раскрытие скобок !(a || b) ==!a && !b; !(a && b) == !a || !b
			
			//c = a || B(); // сокращенное вычисление логического выражения
			//c = a | B();  // полное вычисление логического выражения
			
			//c = a && B(); // сокращенное вычисление логического выражения
			//c = a & B();  // полное вычисление логического выражения

			System.out.println(c);
		}
		{
			int a = 5; // 0101
			int b = 7;  // 0111
			
			// БИТОВАЯ И
			int c  = a & b; // 0101 == 5
			
			// БИТОВАЯ ИЛИ
			c  = a | b; // 0111 == 7
			
			// БИТОВОЕ ОТРИЦАНИЕ
			c = ~a; // -x == ~x + 1   ~x = -x-1
			
			// БИТОВАЯ ИСКЛЮЧАЮЩАЯ ИЛИ (xor)
			c = a ^ b; // 0010
			
			// БИТОВЫЙ СДВИГ ВЛЕВО
			c = a << 2; // 0101 << 2 == 010100
			
			// БИТОВЫЙ СДВИГ ВПРАВО (С СОХРАНЕНИЕМ ЗНАКА)
			c = a >> 2; // 0101 >> 2 == 0001
			
			// БИТОВЫЙ СДВИГ ВПРАВО (БЕЗ СОХРАНЕНИЯ ЗНАКА)
			c = a >>> 2; // 0101 >> 2 == 0001
			
			System.out.println(c);
			
			
		}
		{
			int n = 10;
			
			boolean r = (n / 2) == (n  - 5);
			
			// ==
			// !=
			// >
			// <
			// >=
			// <=
			
			// попадает ли n в диапазон от 0 до 100
			r = (n >= 0) && (n <= 100);
			
			System.out.println(r);
			
			
			
		}
		
	}
	
	static boolean B() {
		System.out.println("B()");
		return false;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
