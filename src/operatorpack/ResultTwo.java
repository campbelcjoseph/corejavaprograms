package operatorpack;
import java.util.Scanner;

public class ResultTwo {

	public static void main(String[] args) {
		int numOne;
		int numTwo;
		int result;

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter numOne=: ");
		numOne = sc.nextInt();

		System.out.println("Enter numTwo=: ");
		numTwo = sc.nextInt();

		result = (numOne > numTwo) ? numOne : numTwo;
		System.out.println("result is: " + result);
		
		sc.close();

	}

}
