package practicequestion;

import java.util.Scanner;

public class ReverseAString {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String:");
		String str = sc.next();

		char[] arr = str.toCharArray();

		System.out.println("Reverse of String " + str + "is =");

		for (int i = (arr.length) - 1; i >= 0; i--) {
			System.out.print(arr[i] + " ");
			sc.close();
		}

	}

}
