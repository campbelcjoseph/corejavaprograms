package arraypack;

public class ArrayProgramOne {

	public static void main(String[] args) {
		int countPositive = 0;
		int countNegative = 0;
		int countZero = 0;
		int[] array = { 23, 5, 78, 0, -2, 4, -12, 73, 0, -89, -34 };

		for (int i = 0; i < array.length; i++) {
			if (array[i] < 0) {
				countNegative++;
			}
		}
		System.out.println("No of negative elements:" + countNegative);
		for (int i = 0; i < array.length; i++) {
			if (array[i] > 0) {
				countPositive++;
			}
		}
		System.out.println("No of positive elements:" + countPositive);
		for (int i = 0; i < array.length; i++) {
			if (array[i] == 0) {
				countZero++;
			}
		}
		System.out.println("No of Zero elements:" + countZero);

	}

}
