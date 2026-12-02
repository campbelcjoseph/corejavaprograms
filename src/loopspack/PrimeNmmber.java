package loopspack;

import java.util.Scanner;

public class PrimeNmmber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number:");
		int num = sc.nextInt();

		if (num <= 1) {
			System.out.println(num + " is not prime.");

		} else {
			int i;
			for (i = 2; i < num; i++) {
				if (num % i == 0) {
					System.out.println(num + " is not prime.");
					break;
				}

			}
			if (num == i) {
				System.out.println(num + " is prime");

			}

		}

		sc.close();

	}

}
