package com.practice.work.seven;
/**
 * Display the multiplication table of 5, stop if product exceeds 30 using break
 */
public class TaskFive {

	public static void main(String[] args) {
		int number = 5;
		
		for(int i=1; i<=10; i++) {
			int res = number*i;
			if(res > 30) {
				break;
			}
			System.out.println(i + " x " + number + " = " + res);
		}
		

	}

}
