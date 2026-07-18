package ru.specialist;

import java.util.Scanner;
import java.util.Arrays;

public class App {

	public static void main(String[] args) {
		/*int x1 = 100, x2 = 200, x3 = 300;
		
		System.out.println( x1 );
		System.out.println( x2 );
		System.out.println( x3 );*/
		
		/*int[] nums = new int[3]; // заполняет 0
		nums[0] = 100;
		nums[1] = 200;
		nums[2] = 300;*/
		//int[] nums = new int[] {100, 200, 300};
		
		int[] nums = {100, 200, 300}; // только в операторе инициализации переменной
		
		// nums.length // final
		for(int i = 0; i < nums.length; i++)
			System.out.println( nums[i] );
		
		String[] courses = //new String[]
				{ "Java Client-Server", "Java 1. Base", "Spring", "Java 2. OOP" };
		
		// массив изменится
		//for(int i = 0; i < courses.length; i++)
		//	courses[i] = courses[i].toUpperCase(); // modify array element
		
		// массив не изменится !!!
		for(String course : courses)
			course = course.toUpperCase();  // modify copy, array unmodified
		
		//for(int i = 0; i < courses.length; i++)
		//	System.out.println( courses[i] );
		
		Arrays.sort(courses);
		
		// foreach
		for(String course : courses)
			System.out.println( course );
		
		
		/*System.out.print("Введите количество вещественных чисел: ");
		int size = new Scanner(System.in).nextInt();
		double[] doubles = new double[size];
		System.out.println(doubles.length);*/
		
		int[] empty = new int[0]; // это не null !!!
		
		nums = new int[] {12, 3, 56, 67, 13, 1000, 25, 75, 34, 15};
		
		// Сложность O(n)
		int min = nums[0];
		int max = nums[0];
		for(int i = 0; i < nums.length; i++) {
			if (nums[i] < min) min = nums[i]; // O(1)
			if (nums[i] > max) max = nums[i];
		}
		
		int summa = 0;
		for(int k : nums) summa += k;
		
		double avg = (double)summa / nums.length;
		
		for(int k : nums) System.out.printf("%-5d", k); System.out.println();
		
		System.out.printf("Min: %d\nMax: %d\nSum: %d\nAvg: %f\n",
				min, max, summa, avg);
		
		/*
		// Bubble sort O(n^2)
		for(int i = 0; i < nums.length; i++) {
			for(int j = i+1; j < nums.length; j++) {
				if (nums[i] > nums[j]) {
					int k = nums[i];
					nums[i] = nums[j];
					nums[j] = k;
				}
			}
		}*/
		
		// в среднем O(n*log(n)), в лучшем случае O(n)
		// qsort
		Arrays.sort(nums); // тип элемента должен реализовывать интерфейс Comparable
		
		for(int k : nums) System.out.printf("%-5d", k); System.out.println();
		
		// value type
		{
			int x = 10;
			int y = x; // copy value x to y
			x++;
			System.out.printf("x = %d\ny = %d\n", x, y); // 11 10
		}
		
		// reference type
		{
			int[] x = {10};
			int[] y = x; // copy reference (копирование ссылки на тот же массив)
			//int[] y = x.clone(); //copy array (создание копии массива и новой ссылки на копию)
			x[0]++;
			System.out.printf("x[0] = %d\ny[0] = %d\n", x[0], y[0]); // 11 11
		}
		
		int[][] matrix = //new int[2][] 
			{
				{1, 2, 3},
				{4, 5}
			};
		
		System.out.println(matrix.length);
		
		for(int i = 0; i < matrix.length; i++) {
			for(int j = 0; j < matrix[i].length; j++ )
				System.out.printf("%-4d", matrix[i][j]);
			System.out.println();
		}
		
		

	}
	
	

}
