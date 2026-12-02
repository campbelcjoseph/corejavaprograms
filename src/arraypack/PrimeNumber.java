package arraypack;

public class PrimeNumber {

	public static void main(String[] args) {
		int[] array = { 23, 5, 78, 0, 2, 4, 12, 73, 0, 89, 34 };

		for (int i : array) {
			boolean isPrime = true;

			for (int j = 2; j < i; j++) {
				if (i % j == 0) {
					isPrime = false;
					break;
				}

			}

			if (isPrime) {
				System.out.println(i);
			}
		}
	}

}
