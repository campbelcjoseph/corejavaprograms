package loopspack;

import java.util.Scanner;

public class DoWhileCalculator {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num1;
		int num2;
		int choice;
		char option;
		do {
			System.out.println("======Operation Menu======");
			System.out.println("1: Addition");
			System.out.println("2: Substraction");
			System.out.println("3: Multiplication");
			System.out.println("4: Division");
			System.out.println("5: Exit");
			System.out.println("Enter num1:");
			num1=sc.nextInt();
			System.out.println("Enter num2:");
			num2=sc.nextInt();
			System.out.println("Enter Your Choice....");
			choice=sc.nextInt();

			switch (choice) {
			case 1:
				System.out.println("Result:" +(num1+num2));
				break;
			case 2:
				System.out.println("Result:" +(num1-num2));
				
				break;
			case 3:
				System.out.println("Result:" +(num1*num2));
				
				break;
			case 4:
				System.out.println("Result:" +(num1/num2));
				
				break;
			case 5:
				System.out.println("calcultor stopped....");
				System.exit(choice);
			default:
				System.out.println("invalid operations");

			}
			System.out.println("do you want to continue if yes select [y] otherwise[N]");
			option=sc.next().charAt(0);
			if(option=='n' || option=='N') {
				break;
			}
			
		} while (true);


	}

}
