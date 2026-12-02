package arraypack;

public class SecondSmallest {

	public static void main(String[] args) {
		int[] array = { 23, 5, 78, 0, -2, 4, -12, 73, 0, -89, -34 };

		for (int i = 0; i < array.length; i++) {
			for (int j = i + 1; j < array.length; j++) {
				if (array[i] > array[j]) {
					int temp = array[i];
					array[i] = array[j];
					array[j] = temp;
				}
			}
		}

		System.out.println("Second smallest element of array=" + array[1]);

	}

}
