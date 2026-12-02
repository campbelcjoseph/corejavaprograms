package arraypack;

public class SimpleArray {

	public static void main(String[] args) {
		int[] anArray = new int[5];
		anArray[3] = 4;
		anArray[2] = 3;
		int[] array = { 1, 2, 3, 4, 5 };

		for (int i = 0; i < anArray.length; i++) {
			System.out.println(anArray[i]);
		}

		// System.out.println(Arrays.toString(array));
		for (int i = 0; i < array.length; i++) {
			System.out.println(array[i]);
		}

	}

}
