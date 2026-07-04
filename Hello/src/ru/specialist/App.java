package ru.specialist;

import java.util.Scanner;

public class App {

	public static void main(String[] args) {
		var sc = new Scanner(System.in);
		System.out.print("Введите ваше имя: ");
		String userName = sc.nextLine();
		
		//if (userName.isBlank()) userName = "Незнакомец";
		userName = (!userName.isBlank()) ? userName : "Незнакомец";
		
		System.out.printf("Привет, %s!", userName);
		
		//System.out.printf("Привет, %s!", 
		//		(!userName.isBlank()) ? userName : "Незнакомец");
		
		/*if (!userName.isBlank())
			System.out.printf("Привет, %s!", userName);
		else
			System.out.printf("Привет, Незнакомец!");*/
		
		

	}

}
