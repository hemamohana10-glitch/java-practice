package com.voting;
//switch statement 
public class program4 {
	public static void main(String[] args) {
		int age = 20;
		int choice = (age >= 18) ? 1 : 0;
		switch (choice) {
		case 1:
			System.out.println("Eligible to vote");
			break;
		case 0:
			System.out.println("Not eligible to vote");
			break;
		default:
			System.out.println("Invalid choice");
		}
	}
}
