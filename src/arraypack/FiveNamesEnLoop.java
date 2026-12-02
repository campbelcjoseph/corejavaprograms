package arraypack;

import java.util.Scanner;

public class FiveNamesEnLoop {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String[] arr = new String[5];
		System.out.println("Enter elements of array:");
		for (int i = 0; i < 5; i++) {
			arr[i] = sc.next();
		}

		for (String num : arr) {
			System.out.println(num);
		}
		sc.close();

	}

}
