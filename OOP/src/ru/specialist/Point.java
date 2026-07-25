package ru.specialist;

public class Point implements Comparable<Point>{
	
	public int x;
	public int y;
	
	
	public void draw() {
		System.out.printf("Point(%d, %d)\n", this.x, this.y);
	}
	
	public Point() {
		this(0, 0);
	}
	
	public Point(int x, int y) {
		this.x = x;
		this.y = y;
	}
	
	public double distance() {
		return Math.sqrt(x*x + y*y);
	}
	
	@Override
	public int compareTo(Point p) {
		double d1 = this.distance();
		double d2 = p.distance();
		
		if (d1 > d2) return 1;
		if (d1 < d2) return -1;
		
		return 0;
	}

}
