package variablepack;

public class LocalVaribles {
	//user defined Default method
	public void sum() {
		// a and b are local varibles
		int a = 20;
		int b = 10;
		System.out.println("sum = " +(a+b));
	}

	public static void main(String[] args) {
		LocalVaribles varibles = new LocalVaribles();
		varibles.sum();
		

	}

}
