package ru.specialist;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class App {
	
	public static int[] inputArray() {
		try (var sc = new Scanner(System.in)) {
			System.out.print("Введите размер массива: ");
			int size = sc.nextInt();
			int[] nums = new int[size];
			for(int i = 0; i < nums.length; i++) {
				try 
				{
					System.out.printf("[%d] = ", i + 1);
					nums[i] = sc.nextInt();
				} catch(InputMismatchException ex) {
					sc.next();
					i--;
					continue;
				}
			}
			return nums;
		}
	}
	
	public static int[] analyzeArray(int[] nums) {
		int min = nums[0];
		int max = nums[0];
		int summa = 0;
		for(int i = 0; i < nums.length; i++) {
			summa += nums[i];
			if (nums[i] < min) min = nums[i]; 
			if (nums[i] > max) max = nums[i];
		}
		return new int[] {min, max, summa};
	}
	
	public static void print(int min, int max, int summa, double avg, double mediana) {
		System.out.printf("Min: %d\nMax: %d\nSum: %d\nAvg: %.3f\nMed: %.3f\n",
				min, max, summa, avg, mediana);
	}
	
	public static void printArray(int[] nums) {
		for(int k : nums) System.out.printf("%-5d", k);
		System.out.println();
		
	}
	
	public static double average(int... nums) {
		int summa = 0;
		for(int k : nums)
			summa += k;
		
		return (double)summa / nums.length;
	}
	
	/**
	 * Calculate median value
	 * Side effect: array will be sorted !!
	 * @param nums
	 * @return
	 */
	public static double mediana(int... nums) {
		//nums = nums.clone();
		Arrays.sort(nums);
		if (nums.length % 2 == 1) // нечетное
			return nums[ nums.length / 2 ];
		else // четное
			return (nums[ nums.length / 2 - 1] + nums[ nums.length / 2 ]) / 2d;
			
	}
	

	public static void main(String[] args) {
		//int[] m = inputArray();
		int[] m = {12, 3, 56, 67, 13, 100, 25, 75, 34};
		printArray(m);
		
		int[] r = analyzeArray(m);
		double avg = average(m);
		//double mediana = mediana(m.clone());
		double mediana = mediana(m);
		
		printArray(m);
		
		print(r[0], r[1], r[2], avg, mediana);
		
		System.out.println( average(10, 20, 30, 40) );
		System.out.println( mediana(10, 20, 30, 40) );

	}

}
