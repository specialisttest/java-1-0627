package ru.specialist;

import java.util.Scanner;

public class App {

	public static void main(String[] args) {
		System.out.print("Введите число ворон на ветке: ");
		var sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		/*String v;
		switch (n) {
			case 1 : v = "ворона"; break;
			case 2,3,4 : v = "вороны"; break;
			default : v = "ворон"; 
		}*/
		
		String v;
		int n2 = n % 100;
		if ( (n2 >= 11) && (n2 <= 14) )
			v = "ворон";
		else
			v = switch ( n % 10  ) {
				case 1 -> "ворона";
				case 2,3,4 -> "вороны";
				default -> "ворон";
			};
		
		
		System.out.printf("На ветке %d %s\n", n, v);
		

	}

}
