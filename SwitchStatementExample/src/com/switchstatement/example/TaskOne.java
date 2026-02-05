package com.switchstatement.example;
import java.util.Scanner;

/**
 * Simple calculator
 */

public class TaskOne {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double numberOne = sc.nextDouble();

        System.out.print("Enter second number: ");
        double nummberTwo = sc.nextDouble();

        System.out.print("Choose an operator (+, -, *, /): ");
        char operator = sc.next().charAt(0);

        double result;
        
        switch(operator) {
        	
        case '+':
        	result = numberOne + nummberTwo;
        	System.out.println("Result: " + result);
        	break;
        	
        case '-':
        	result = numberOne - nummberTwo;
        	System.out.println("Result: " + result);
        	break;	
        	
        case '*':
        	result = numberOne * nummberTwo;
        	System.out.println("Result: " + result);
        	break;
        	
        case '/':
            if (numberOne != 0) {
                result = numberOne / nummberTwo;
                System.out.println("Result: " + result);
            } else {
                System.out.println("Invalid inputs");
            }
            break;
            
        default:
            System.out.println("Invalid operator!");
        	
        }
        
        
        sc.close();

	}

}
