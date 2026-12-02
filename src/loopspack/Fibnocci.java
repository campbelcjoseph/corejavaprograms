package loopspack;

import java.util.Scanner;

public class Fibnocci {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number:");
		int n = sc.nextInt();
		int a = 0;
		int b = 1;
		System.out.println("fibinocci series:");
		for (int i = 0; i <= n; i++) {

			System.out.println(a + " ");
			int next = a + b;
			a = b;
			b = next;

		}
		sc.close();

	}

}
