package com.techelevator;

import java.util.Scanner;

public class DecimalToBinary {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		System.out.print("Input space separated values: ");

		String[] inputs = scanner.nextLine().split(" ");
		for (int i = 0; i < inputs.length; i++) {
			System.out.println(inputs[i] + " in binary is " + binary(Integer.parseInt(inputs[i])));
		}

	}

	static String binary(int num){
		if (num == 0){
			return "";
		} else{
			return String.valueOf(binary(num/2)) + String.valueOf(num%2);
		}
	}




}