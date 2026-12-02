package arraypack;

public class SumOfAnArray {

	public static void main(String[] args) {
		int[] array = { 23, 5, 78, 0, -2, 4, -12, 73, 0, -89, -34 };
		int sum = 0;
		for (int i : array) {
			sum += i;
		}
		System.out.println("Sum of array=" + sum);

	}

}
