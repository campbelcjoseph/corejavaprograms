package arraypack;

import java.util.Scanner;

public class EvenNumbers {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n;
		int[] arr;
		System.out.println("Enter the size if array:");
		n = sc.nextInt();
		arr = new int[n];

		System.out.println("Enter items in to Array");

		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();

		}
		System.out.println("Even numbers are:");
		for (int i = 0; i < n; i++) {
			if (arr[i] % 2 == 0) {
				System.out.println(arr[i]);
			}
		}
		sc.close();

	}

}
