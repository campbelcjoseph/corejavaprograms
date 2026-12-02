package decisionpack;

import java.util.Scanner;

public class SwitchAdd {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num1;
		int num2;
		char opr;

		System.out.println("Enter num1:");
		num1 = sc.nextInt();
		System.out.println("Enter num2:");
		num2 = sc.nextInt();
		System.out.println("Enter opr:");
		opr = sc.next().charAt(0);

		switch (opr) {
		case '+':
			System.out.println("Addition:" + (num1 + num2));
			break;
		case '-':
			System.out.println("Difference:" + (num1 - num2));
			break;
		case '*':
			System.out.println("Multiplication:" + (num1 * num2));
			break;
		case '/':
			System.out.println("Division:" + (num1 / num2));
			break;
		case '%':
			System.out.println("Modulus:" + (num1 % num2));
			break;
		default:
			System.out.println("invalid");
		}

		sc.close();

	}
}
