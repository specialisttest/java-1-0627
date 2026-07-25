package ru.specialist;

import java.util.Arrays;

public class App {
	
	public static void printSalary(String name, int salary) {
		System.out.printf("Salary for: %s is %d\n", name, salary);
	}

	public static void main(String[] args) {
		// модель сущности предметной области
		String name = "Sergey";
		int salary = 1000;
		
		String name2 = "Andrey";
		int salary2 = 100;
		
		printSalary(name, salary2); // перепутали
		printSalary(name2, salary);
		
		Course c1 = new Course("Java 1. Base level", 40);
		
		//c1.title = "Java 1. Base level";
		//c1.length = 40;
		
		//c1.print(); // this == c1
		
		Course c2 = new Course("Java 2. OOP", 40);
		
		//c2.title = "Java 2. OOP";
		//c2.length = 40;
		
		//c2.print(); // this == c2
		
		Course cx = new Course();
		//cx.print(); // this == cx
		
		Course[] courses = new Course[] {c2, c1, cx, new Course("Pattern OOP", 24)};
		
		for(Course c : courses)	c.print();
		
		System.out.println("==== Sorted Courses ====");
		Arrays.sort(courses);
		
		for(Course c : courses)	c.print();
		
		
		Point p1 = new Point(1,1);
		Point p2 = new Point(3,4);
		Point p3 = new Point();
		
		p1.draw();
		p2.draw();
		p3.draw();
		
		System.out.println(p1.distance());
		System.out.println(p2.distance());
		System.out.println(p3.distance());
		
		
		Point[] points = { p1, p2, p3 };
		Arrays.sort(points);
		
		for(Point p : points) p.draw();
		
		
		
		
		
		
		
	}

}
