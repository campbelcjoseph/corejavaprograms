package arraypack;

public class EnLoopArray {

	public static void main(String[] args) {
		String[][] twoDArray = { { "Campbel", "Ronald", "Jithu" }, { "10", "20", "30" },
				{ "Neljo", "Pullan", "Sneha" } };
		for (String[] rowValue : twoDArray) {
			for (String colValue : rowValue) {
				System.out.print(colValue + "\t");
			}
			System.out.println();

		}
	}

}
