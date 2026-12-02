package operatorpack;
import java.util.Scanner;

public class LargestOfThree {

	public static void main(String[] args) {
		int numOne;
		int numTwo;
		int numThree;
		int result;
		
		
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter numOne:");
		numOne=sc.nextInt();
		System.out.println("Enter numTwo:");
		numTwo=sc.nextInt();
		System.out.println("Enter numThree:");
		numThree=sc.nextInt();
		
		
		result=((numOne > numTwo)? ((numOne>numThree)? numOne:numThree) :(numTwo>numThree)?numTwo:numThree);
		System.out.println("result  is "+result);
		sc.close();

	}

}
