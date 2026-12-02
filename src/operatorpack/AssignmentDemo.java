package operatorpack;

public class AssignmentDemo {

	public static void main(String[] args) {
		int no = 4;
		int num;
		num = no;
		System.out.println("num using = operator -> " + num);
		System.out.println("num+= -> " + (num += 2));
		System.out.println("num-= -> " + (num -= 1));
		System.out.println("num*= -> " + (num *= 7));
		System.out.println("num/= -> " + (num /= 3));
		System.out.println("num%= -> " + (num %= 2));

	}

}
