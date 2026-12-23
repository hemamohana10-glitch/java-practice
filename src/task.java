//TASK GIVEN TECHNICAL//
class Main {

	// Type 1: No parameters, No return value
	static void add1() {
		System.out.println("Hello Java");
	}

	// Type 2: With parameters, No return value
	static void add2(int a, int b) {
		System.out.println("Sum = " + (a + b));
	}

	// Type 3: No parameters, With return value
	static int add3() {
		return 10 + 20;
	}

	// Type 4: With parameters, With return value
	static int add4(int a, int b) {
		return a + b;
	}

	public static void main(String[] args) {

		add1();

		add2(10, 20);
			
		System.out.println("Sum = " + add3());

		System.out.println("Sum = " + add4(30, 40));
	}
}
