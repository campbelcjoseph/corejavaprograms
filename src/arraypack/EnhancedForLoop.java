package arraypack;

public class EnhancedForLoop {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 5 };
		for (int num : arr) {
			// System.out.println(num);
			num = 5;
			System.out.println(num);
		}
		for (int i = 0; i < 5; i++) {
			System.out.println(arr[i]);
		}

	}

}
