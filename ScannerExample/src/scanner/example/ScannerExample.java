package scanner.example;

import java.util.Scanner;

public class ScannerExample {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter your name: ");
		String name = sc.nextLine();
		
		System.out.print("Enter your age: ");
		int age = sc.nextInt();
		sc.nextLine();
		
		System.out.print("Enter your address: ");
		String address = sc.nextLine();
		
		System.out.print("Enter your email: ");
		String email = sc.nextLine();
		sc.nextLine();
		
		System.out.println("Hello " + name);
		System.out.println("Age: " + age);
		System.out.println("address: " + address);
		System.out.println("email: " + email);
		
		sc.close();

	}

}
