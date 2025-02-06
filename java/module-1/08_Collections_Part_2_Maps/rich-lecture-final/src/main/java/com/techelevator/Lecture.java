package com.techelevator;

import java.sql.SQLOutput;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class Lecture {

	public static void main(String[] args) {

		System.out.println("####################");
		System.out.println("        MAPS");
		System.out.println("####################");
		System.out.println();

		//Declaration

		Map<String, String> nameToZipcode = new HashMap<>();

		// Adding Map Entry(ies)

		nameToZipcode.put("Bob", "19101");
		nameToZipcode.put("Mary", "08014");
		nameToZipcode.put("Timmeh", "92104");

		// Retrieving ( Use Keys )

		System.out.println( "Bob lives in: " + nameToZipcode.get("Bob") );
		System.out.println( "Mary lives in: " + nameToZipcode.get("Mary") );
		System.out.println( "Timmeh lives in: " + nameToZipcode.get("Timmeh") );

		//Retrieving Keys

		System.out.println("Hmmm");

		for(String keyVal : nameToZipcode.keySet()){
			System.out.println( "Key '" + keyVal + "' is in the map");
		}

		// How can I print out the names and zips without hardcoding the name key?

		System.out.println("**********************");
		System.out.println("print out the names and zips without hardcoding the name key");
		System.out.println("**********************");

		for(String name : nameToZipcode.keySet()){

			System.out.println( name + " lives in " + nameToZipcode.get(name));

		}

		System.out.println("Enter a new name: ");
		String newName = "Bob";

		System.out.println("Enter " + newName + "'s Zip Code");
		String newZip = "19127";

		String overwriteAnswer = "";

		if(nameToZipcode.containsKey(newName)){
			System.out.println( newName + " ALREADY EXISTS! OVERWRITE? (Y/N)");
			System.out.println("You said (N)o");
			overwriteAnswer = "N";
		}

		if(overwriteAnswer.equals("Y")){
			nameToZipcode.put(newName, newZip);
		}



		for(String name : nameToZipcode.keySet()){

			System.out.println( name + " lives in " + nameToZipcode.get(name));

		}

		//REMOVING MAP ENTRIES

		System.out.println("**********************");

		nameToZipcode.remove("Timmeh");

		for( Map.Entry<String, String> nameZipEntry : nameToZipcode.entrySet()){
			System.out.println( nameZipEntry.getKey() + " lives in " + nameZipEntry.getValue() );
		}

	}

}
