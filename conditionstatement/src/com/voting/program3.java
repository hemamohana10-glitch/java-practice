package com.voting;
public class program3 {
	public static void main(String[] args) {
		int age = 20;
//else if condition 
		if (age >= 18 && age < 60) {
			System.out.println("Eligible to vote");
		} else if (age >= 60) {
			System.out.println("Senior citizen voter");
		} else {
			System.out.println("Not eligible to vote");
		}
	}
}
