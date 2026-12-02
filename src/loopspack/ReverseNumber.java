package loopspack;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num;
		int remainder;
		int rev = 0;

		System.out.println("Enter A Number");
		num = sc.nextInt();
		int A = num;
		while (num > 0) {
			remainder = num % 10;
			rev = rev * 10 + remainder;
			num /= 10;
		}
		System.out.println("Reverse of " + A + "= " + rev);
		sc.close();

	}

}
