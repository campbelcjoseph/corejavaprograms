package decisionpack;

import java.util.Scanner;

public class LoginSystem {

	public static void main(String[] args) {
		int u_name = 1234;
		int password = 345678;
		int otp = 123;

		int userName;
		int password1;
		int otp1;

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the Username;");
		userName = sc.nextInt();
		if (u_name == userName) {
			System.out.println("Enter the password:");
			password1 = sc.nextInt();
			if (password == password1) {
				System.out.println("Enter the otp:");
				otp1 = sc.nextInt();
				if (otp == otp1) {
					System.out.println("Access Granted");
				}

			} else {
				System.out.println("Invalid Passowrd");
			}
		} else {
			System.out.println("Invalid Username");
		}

		sc.close();

	}

}
