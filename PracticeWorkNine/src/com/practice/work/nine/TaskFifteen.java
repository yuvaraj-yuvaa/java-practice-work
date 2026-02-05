package com.practice.work.nine;
//ShopItem with data members itemName, quantity, price calculate total price

class ShopItem {
	String itemName;
	int quantity;
	double price;
	
	void shopItem() {
		double total = quantity * price;
		System.out.println("Total price: " + total);
	}
	
}
public class TaskFifteen {

	public static void main(String[] args) {
		
		ShopItem shopItem = new ShopItem();
		shopItem.itemName = "Rice";
		shopItem.quantity = 3;
		shopItem.price = 67.5;
		shopItem.shopItem();

	}

}
