package loopspack;

import java.util.Scanner;

public class AtmDemo_InfiniteDoWhile {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int choice;
		int balance = 10000;
		do {
			System.out.println("======ATM MENU======");
			System.out.println("1: check Balance");
			System.out.println("2: Withdraw");
			System.out.println("3: Exit");
			System.out.println("Enter Your Choice....");
			choice = sc.nextInt();

			switch (choice) {
			case 1:
				System.out.println("Balance=" + balance);
				break;
			case 2:
				System.out.println("Enter Amount to Withdraw");
				int amount = sc.nextInt();
				balance -= amount;
				System.out.println("remaining Balance=" + balance);
				break;
			case 3:
				System.out.println("Thank you.......");
				System.exit(0);
			default:
				System.out.println("invalid");

			}

		} while (true);

	}

}
