package arraypack;

public class EnchancedLoop2DArray {

	public static void main(String[] args) {
		int[][] twoDArray= {{1,2,3,},{3,4,5},{5,6,7}};
		for(int[] rowValue:twoDArray) {
			for(int colValue:rowValue) {
				System.out.println(colValue+"\t");
			}
			System.out.println();
				
		}
	}

}
