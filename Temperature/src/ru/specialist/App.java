package ru.specialist;

import java.util.Scanner;;

public class App {

	public static void main(String[] args) {
		
		// ВВОД ДАННЫХ
		Scanner sc = new Scanner(System.in);
		System.out.print("Введите температуру в градусах цельсия: ");
		double tc = sc.nextDouble();
		
		
		// ОБРАБОТКА ДАННЫХ
		double tf = tc * 9 / 5 + 32;
		
		// ВЫВОД ДАННЫХ
		System.out.printf("Температура в градусах Фаренгейта: %.2f\n", tf);
		
	}

}
