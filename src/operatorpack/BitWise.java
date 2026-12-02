package operatorpack;

public class BitWise {

	public static void main(String[] args) {
		int numOne = 12;
		int numTwo = 25;

		System.out.println(Integer.toBinaryString(numOne) + " & | ^ " + Integer.toBinaryString(numTwo));

		System.out.println(numOne & numTwo);

		System.out.println(numOne | numTwo);

		System.out.println(numOne ^ numTwo);
		System.out.println(Integer.toBinaryString(17));
		System.out.println(17>>2);

	}

}
