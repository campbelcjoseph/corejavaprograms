package variablepack;

public class LocalVariablesDemo {

	void add(int a, int b) {
		int sum = a + b;
		System.out.println("Sum =" + sum);
	}

	void sub(int a, int b) {
		int diff = a - b;
		System.out.println("Difference = " + diff);
	}

	void mul(int a, int b, int c) {
		int result = a * b * c;
		System.out.println("result=" + result);
	}

	void div(double a, double b) {
		double division = a / b;
		System.out.println("Division=" + division);
	}

	public static void main(String[] args) {

		LocalVariablesDemo demo = new LocalVariablesDemo();
		demo.add(100, 120);
		demo.sub(90, 10);
		demo.mul(30, 100, 2);
		demo.div(11, 2);

	}

}
