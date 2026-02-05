package conditionalStatementsExample;

import java.util.Scanner;

public class ConditionalStatementsExample {

	public static void main(String[] args) {
		
		int age = 18;
		
		if(age >= 18) {
			System.out.println("Eligible for vote");
		}
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Please enter your age: ");
		int userAge = sc.nextInt();
		
		
		if(userAge >= 18) {
			System.out.println("Eligible for vote");
		} else {
			System.out.println("Not eligible for vote");
		}
		

        if (userAge >= 0 && userAge <= 12) {
            System.out.println("Child");
        } else if (userAge >= 13 && userAge <= 19) {
            System.out.println("Teenager");
        } else if (userAge >= 20 && userAge <= 59) {
            System.out.println("Adult");
        } else if (userAge >= 60) {
            System.out.println("Senior");
        } else {
            System.out.println("Invalid age");
        }
		
		sc.close();

	}

}
