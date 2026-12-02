package arraypack;

public class TwoDimensionalArray {

	public static void main(String[] args) {
		String[][] names = { { "Mr", "Mrs", "Ms" }, { "Arun", "priya" } };
		System.out.println(names[0][0] + names[1][0]);
		System.out.println(names[0][1] + names[1][1]);
		System.out.println(names[0][2] + names[1][1]);

		for (int i = 0; i < 2; i++) {
			for (int j = 0; j < 3; j++) {
				System.out.print(names[i][j] + " ");
			}
			System.out.println();

		}

	}

}
