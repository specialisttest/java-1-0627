package ru.specialist;

import java.time.LocalDate;
import java.time.LocalTime;

import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.IOException;

import java.util.Scanner;

public class App {

	public static void main(String[] args) throws IOException {
		
		//String name = "Сергей";
		//int age = 49;
		
		/*System.out.print("Введите ваше имя: ");
		BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
		String name = reader.readLine();
		
		System.out.print("Введите ваш возраст: ");
		//int Integer.parseInt(String)
		//double Double.parseDouble(String)
		int age = Integer.parseInt(reader.readLine());
		*/
		Scanner sc  = new Scanner(System.in);
		//sc.nextInt
		//sc.nextLine
		//sc.nextDouble
		System.out.print("Введите ваше имя: ");
		String name = sc.nextLine();
		System.out.print("Введите ваш возраст: ");
		int age = sc.nextInt();
		
		
		// Привет, Сергей - 49!
		
		//System.out.println(name);
		//System.out.println(age);
		
		//System.out.print(name);
		//System.out.print(age);
		
		//System.out.write
		System.out.printf("Привет, %s - %d!\n", name, age);
		//System.out.println();
		
		String result = String.format("Привет, %2$-20s - 0x%1$x!\n", age, name);
		System.out.println( result );
		
		double d = 2.569;
		
		System.out.printf("d = %10.2f\n", d);
		
		LocalDate today = LocalDate.now();
		
		System.out.printf("Today: %tF\n", today);
		
		System.out.printf("Today: %1$td.%1$tm.%1$tY\n", today);
		System.out.printf("Today: %td.%<tm.%<tY\n", today);
		
		
		

	}

}
