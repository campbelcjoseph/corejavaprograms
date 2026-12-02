package operatorpack;

public class LogicalDemo {

	public static void main(String[] args) {
		int numOne = 20;
		int numTwo = 10;
		int numThree = 5;

		System.out.println((numOne > numTwo) && (numOne > numThree));
		System.out.println((numOne > numTwo) && (numThree > numTwo));
		System.out.println((numOne > numTwo) || (numThree > numTwo));
		System.out.println((numOne < numTwo) && (numThree < numTwo));
		System.out.println(!(numTwo == numThree));
		System.out.println(!(numTwo > numThree));

	}

}
