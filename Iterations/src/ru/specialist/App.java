package ru.specialist;

public class App {

	public static void main(String[] args) {
		
		for( int i = 1; i <= 10; ++i ) {
			if (i == 4) continue;
			System.out.println( i );
			if (i == 8) break;
		}
		
		for( int i = 100; i > 0; i -= 3)
			System.out.printf("%-4d", i);
		System.out.println();
		
		// 1 2 3 4 ... 10
		// 2 4 6 8 ... 20
		//
		//
label:
		for(int row = 1; row <= 10; row++) {
			for(int col = 1; col <= 10; col++) {
				//if (col == 5) break;
				//if (col == 5) return;
				//if (col == 5) break label; 
		
				System.out.printf("%4d", row*col );
			}
			System.out.println(); // перенос строки
		}
		// break label; прыгнет сюда

		System.out.println("\ncontinue main");
		
		
		// 2 4 8 16 < 1000
		int n = 2000;
		
		
		while ( n < 1000 ) {
			System.out.println(n);
			n *= 2; // n = n * 2;
		}
		
		int x = 2000;
		
		do {
			System.out.println(x);
			//x *= 2;
		} while ( (x *= 2) < 1000);
		
		int hi = 0x5;
		int lo = 0xA;
		
		int code = hi*16+lo; // hi << 4 + lo
		
		char ch = (code >= 32) ? (char) code : ' ';
		
		System.out.printf("%3c", ch);
		System.out.println();
		
		String[] nums = {"Сергей", "Андрей", "Анна"};
		//for(int i = 0; i < nums.length; i++)
		//	System.out.println(nums[i]);
		// while
		//for(String k : nums)
		//	System.out.println(k);
		for(var k : nums)
			System.out.println(k);
		

		
		
		
		
		
		
		
	}

}
