package arraypack;

public class Add2DArray {

	public static void main(String[] args) {
		int[][] arr1 = { { 1, 2 }, { 3, 4 } };
		int[][] arr2 = { { 3, 4 }, { 3, 4 } };

		int[][] arr3 = new int[2][2];

		for (int i = 0; i < 2; i++) {
			for (int j = 0; j < 2; j++) {
				arr3[i][j] = arr1[i][j] + arr2[i][j];
			}
		}

		for (int i = 0; i < 2; i++) {
			for (int j = 0; j < 2; j++) {
				System.out.print(arr3[i][j] + " ");
			}
			System.out.println();
		}

	}

}
