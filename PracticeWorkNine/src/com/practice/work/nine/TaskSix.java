package com.practice.work.nine;
/**
 * Book with instance variable title, author and price. Use method to display the book details
 */

class Book {
	String author;
	String title;
	double price;
	
	void book() {
		System.out.println("Author: " + author);
		System.out.println("Title : " + title);
		System.out.println("Price: " + price);
	}
}

public class TaskSix {

	public static void main(String[] args) {
		Book bookDetails = new Book();
		
		bookDetails.title = "Power of now";
		bookDetails.author = "Eckhart Tolle";
		bookDetails.price = 198.75;
		bookDetails.book();
		
	}

}
