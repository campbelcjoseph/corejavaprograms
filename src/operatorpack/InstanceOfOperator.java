package operatorpack;

class Employee {

}

public class InstanceOfOperator {

	public static void main(String[] args) {
		String str = "luminar";
		Employee obj = new Employee();
		System.out.println("is str an (Object)instance of String?" + (str instanceof String));
		System.out.println("is obj an (Object)instance of Employee?" + (obj instanceof Employee));

	}

}
