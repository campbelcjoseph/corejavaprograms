package decisionpack;

import java.util.Scanner;

public class IfElse {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int age;

		System.out.println("Enter the age:");
		age = sc.nextInt();

		if (age >= 18) {
			System.out.println("ELigible for voting");
		}

		else {
			System.out.println("not eligible");
		}

		sc.close();

	}

}
