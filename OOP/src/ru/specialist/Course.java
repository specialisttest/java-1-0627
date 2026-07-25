package ru.specialist;

public class Course implements Comparable<Course>{
	
	// поля описывают данные (состояние) объектов
	public String title;
	public int length;
	
	// методы описывают операции (поведение) объектов
	public void print() {
		String title = "abc";
		// title - локальная переменная
		// this.title = поле объекта
		
		// this.length == length
		
		// this - автоматическая переменная, содержит ссылку на объект для которого вызван данный метод
		System.out.printf("%s : %d\n", this.title, /*this.*/  length);
	}
	// конструкторы
	public Course() {
		this("Новый курс");
	}
	
	public Course(String title) {
		this(title, 16);
	}
	
	public Course(String title, int length) {
		this.title = title;
		this.length = length;
	}
	
	// методы интерфейса
	
	@Override
	public int compareTo(Course courseToCompare) {
		// сравнить this с объектом courseToCompare
		
		int diff = this.length - courseToCompare.length;
		if (diff == 0) return this.title.compareTo(courseToCompare.title);
		return diff;
		
		//return this.title.compareTo(courseToCompare.title); // по названию
		//return this.length - courseToCompare.length;        // по длительности
		
		//if (this.length > courseToCompare.length) return 1;
		//if (this.length < courseToCompare.length) return -1;
		//return 0;
	}

}
