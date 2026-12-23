package com.voting;

public class program4 {
	public static void main(String[] args) {
		int age = 20;
//switch 
		switch (age) {
		case 13:
			System.out.println(" Not Eligible to vote");
			break;
		case 20:
			System.out.println("Eligible to vote");
			break;
		default:
			System.out.println("Invalid choice");
		}
	}
}
