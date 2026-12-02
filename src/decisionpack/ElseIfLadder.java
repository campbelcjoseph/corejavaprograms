package decisionpack;

import java.util.Scanner;

public class ElseIfLadder {

	public static void main(String[] args) {
		int age;
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the age:");
		age = sc.nextInt();

		if (age >= 60) {
			System.out.println("You are eligible for covid vaccine");
		} else if (age >= 40 && age < 60) {
			System.out.println("you are not eligible for covaccine");

		} else if (age >= 18 && age < 40) {
			System.out.println("you are eligible for covishield");
		} else if (age >= 12 && age < 18) {
			System.out.println("you are not eligible for sputnik V");

		} else {
			System.out.println("not allowed to take covid vaccine");

		}

		sc.close();

	}

}
