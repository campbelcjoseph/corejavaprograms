package loopspack;

import java.util.Scanner;

public class MultiplicatonTable {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int start;
		int end;
		int no;
		System.out.println("Enter the starting Range=");
		start = sc.nextInt();
		System.out.println("Enter the Ending Range=");
		end = sc.nextInt();
		System.out.println("Enter the Multiplier=");
		no = sc.nextInt();

		while (start <= end) {
			int result = start * no;
			System.out.println(start + " * " + no + "=" + result);
			start++;

		}
		sc.close();

	}

}
