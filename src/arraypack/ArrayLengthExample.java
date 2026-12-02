package arraypack;

public class ArrayLengthExample {

	public static void main(String[] args) {
		int[] numbers = { 10, 20, 30, 40, 50 };

		System.out.println("length of array:" + numbers.length);

		System.out.println("array elements:");
		for (int i = 0; i < numbers.length; i++) {
			System.out.println(numbers[i]);
		}
	}

}
