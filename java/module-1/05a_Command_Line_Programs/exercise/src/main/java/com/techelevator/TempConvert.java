package com.techelevator;

import java.util.Scanner;

public class TempConvert {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		System.out.print("Input temperature: ");
		int temp = Integer.parseInt(scanner.nextLine());
		System.out.print("IS the temperature in (F)ahrenheit or (C)elcius? ");
		String tempType = scanner.nextLine();
		if (tempType.equals("C")){
			System.out.println(temp + "F is " + (int)(temp * 1.8 + 32) + "C");

		} else if (tempType.equals("F")){
			System.out.println(temp + "C is " + (int)((temp - 32) / 1.8) + "F");

		} else {
			System.out.println("Invalid input");

		}
	}

}
