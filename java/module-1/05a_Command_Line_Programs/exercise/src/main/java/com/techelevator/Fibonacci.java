package com.techelevator;

import java.util.Scanner;

public class Fibonacci {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		System.out.print("Please enter a number: ");
		int num = Integer.parseInt(scanner.nextLine());
		int currentNum = 1;
		int lastNum = 1;
		int intermediary;

		if(num <= 0){
			System.out.print("0, 1");
		}else {
			System.out.print("0, 1, ");
			while (currentNum <= num) {
				System.out.print(currentNum);
				intermediary = currentNum;
				currentNum += lastNum;
				lastNum = intermediary;
				if (currentNum <= num) {
					System.out.print(", ");
				}
			}
		}
	}

}
