package methodpack;

import java.util.Scanner;

class CartDetails {
	String itemName;
	int quantity;
	double price;

	public CartDetails(String itemName, int quantity, double price) {
		this.itemName = itemName;
		this.quantity = quantity;
		this.price = price;

	}

	double totalAmount() {
		double amount = quantity * price;
		return amount;
	}

	double discount() {
		double newTotal = 0;
		if (totalAmount() > 2000) {
			System.out.println("///Discount Applicable.///");
			newTotal = totalAmount() * (5 / 100);
		} else {
			System.out.println("///Discount not applicable.///");
		}

		return newTotal;
	}

	void displayDetails() {
		System.out.println("=======Shopping cart=======");
		System.out.println("Item:" + itemName);
		System.out.println("Quantity of Item purchased:" + quantity);
		System.out.println("Total Amount=" + totalAmount());
		System.out.println("New Total after Discount(5%)=" + (totalAmount() - discount()));
	}

}

public class shoppingCart {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the name of Item1:");
		String itemName1 = sc.next();
		System.out.println("Enter the quantity of Item1:");
		int quantity1 = sc.nextInt();
		System.out.println("Enter the Price:");
		double price1 = sc.nextDouble();

		CartDetails obj1 = new CartDetails(itemName1, quantity1, price1);

		System.out.println("Enter the name of Item2:");
		String itemName2 = sc.next();
		System.out.println("Enter the quantity of Item2:");
		int quantity2 = sc.nextInt();
		System.out.println("Enter the Price:");
		double price2 = sc.nextDouble();

		CartDetails obj2 = new CartDetails(itemName2, quantity2, price2);

		obj1.displayDetails();

		System.out.println();

		obj2.displayDetails();

		sc.close();

	}

}
