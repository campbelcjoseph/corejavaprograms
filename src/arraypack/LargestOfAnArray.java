package arraypack;

import java.util.Scanner;

public class LargestOfAnArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the no of elements in array:");
		int n = sc.nextInt();
		int[] arr = new int[n];
		int largest = 0;

		System.out.println("Enter the elements of  array:");
		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}

		for (int i = 0; i < n; i++) {
			if (arr[i] > largest) {
				largest = arr[i];
			}
		}
		System.out.print("Largest Element of array=" + largest);
		sc.close();

	}

}
