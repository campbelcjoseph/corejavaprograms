package methodpack;

public class MethodsDemo {

	void show() {
		System.out.println("This is ujust a method");
	}

	String display() {
		return ("Inside display method");

	}

	void add(int a, int b, int c) {
		int sum = a + b;
		System.out.println("sum=" + sum);

	}

	double sum(int a, int b) {
		int sum = a + b;
		return sum;
	}

	public static void main(String[] args) {

		MethodsDemo demo = new MethodsDemo();

		demo.show();

		System.out.println(demo.display());

		demo.add(10, 20, 30);

		double sum = demo.sum(200, 300);

		System.out.println(sum);

	}

}
