package com.practice.work.nine;
import java.util.Scanner;
/**
 * Bank account deposit and withdraw method and display final balance 
 * 
 */

class BankAccountStatus {
	double depositAmount;
	double withdrawAmount;
	double balanceAmount;
	
	
	void accountStatus() {
		double balanceAmount = depositAmount - withdrawAmount;
		
		System.out.println("Deposit amount: " + depositAmount);
		System.out.println("Withdraw amount: " + withdrawAmount);
		System.out.println("-----------------------------------");
		System.out.println("Balance amount: " + balanceAmount);
		
	}
}

public class TaskFive {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		BankAccountStatus accountStatus = new BankAccountStatus();
		
		System.out.println("Enter deposit amount");
		accountStatus.depositAmount = sc.nextDouble();
		
		System.out.println("Enter withdraw amount");
		accountStatus.withdrawAmount = sc.nextDouble();
		
		if(accountStatus.depositAmount >= accountStatus.withdrawAmount) {
			accountStatus.accountStatus();
		} else {
			System.out.println("low balance");
		}
		
		sc.close();
		
		

	}

}
