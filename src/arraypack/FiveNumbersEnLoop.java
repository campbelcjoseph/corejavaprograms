package arraypack;

import java.util.Scanner;

public class FiveNumbersEnLoop {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] arr = new int[5];
		System.out.println("Enter elements of array:");
		for (int i = 0; i < 5; i++) {
			arr[i] = sc.nextInt();
		}

		for (int num : arr) {
			System.out.println(num);
		}
		sc.close();

	}

}
