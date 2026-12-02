package operatorpack;

public class ShiftOperator {

	public static void main(String[] args) {
		int result;
		int num = 5;
		System.out.println("binary of " + num + "=" + Integer.toBinaryString(num));

		result = num >> 3;
		System.out.println("right shift:" + num + ">>3 =>" + result);
		System.out.println("binary of " + result + "=" + Integer.toBinaryString(result));

		result = num << 3;
		System.out.println("left shift:" + num + "<<3 =>" + result);
		System.out.println("binary of " + result + "=" + Integer.toBinaryString(result));
	}

}
