package loopspack;

public class LabeledForLoop {

	public static void main(String[] args) {
		outerLoop: for (int i = 1; i <= 3; i++) {
			System.out.println("outerloop" + i);
			innerLoop: for (int j = 1; j <= 3; j++) {
				System.out.println("innerloop" + j);
				if (j == 2) {
					System.out.println("breaking inner loop whem j is 2");
					break innerLoop;
				}
			}
			if (i == 2) {
				System.out.println("breaking outer loop when i is 2");
				break outerLoop;
			}

		}

	}

}
