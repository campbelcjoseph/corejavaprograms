package operatorpack;

public class ArithmeticOperation {

	public static void main(String[] args) {
		// arithmetic operation
		int a = 20;
		int b = 10;
		System.out.println("Sum =" + (a + b));
		System.out.println("Diff =" + (a - b));
		System.out.println("Res =" + (a * b));
		System.out.println("Div =" + (a / b));
		System.out.println("Rem =" + (a % b));

//		a++;// post increment operator
		System.out.println(++a);
		System.out.println("increment=" + (a));

		a--;// post decrement operator
		System.out.println("a after decrement=" + (a));
	}

}
