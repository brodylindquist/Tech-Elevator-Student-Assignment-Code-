package com.techelevator;

import java.util.Scanner;

public class LinearConvert {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		System.out.print("Input distance: ");
		int distance = Integer.parseInt(scanner.nextLine());
		System.out.print("IS the temperature in (m)eters or (f)eet? ");
		String tempType = scanner.nextLine();
		if (tempType.equals("m")){
			System.out.println(distance + "m is " + (int)(distance * 3.2808399) + "f");

		} else if (tempType.equals("f")){
			System.out.println(distance + "f is " + (int)(distance * 0.3048) + "m");

		} else {
			System.out.println("Invalid input");

		}

	}

}
