package practicequestion;

import java.util.Scanner;

public class Palindrome {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number:");
		int num = sc.nextInt();

		int orginal = num;
		int reverse = 0;

		while (num > 0) {
			int temp = num % 10;
			reverse = reverse * 10 + temp;
			num = num / 10;
		}

		if (orginal == reverse) {
			System.out.println("Number is palindrome");
		}

		else {
			System.out.println("Not palindrome.");
		}
		sc.close();

	}
}
