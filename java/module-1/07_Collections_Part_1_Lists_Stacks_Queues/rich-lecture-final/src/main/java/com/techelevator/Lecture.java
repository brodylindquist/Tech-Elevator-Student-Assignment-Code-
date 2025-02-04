package com.techelevator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Lecture {

	public static void main(String[] args) {
		System.out.println("####################");
		System.out.println("       LISTS");
		System.out.println("####################");

		List<String> guestList = new ArrayList<>();

		guestList.add("Bob");
		guestList.add("Mary");
		guestList.add("Jen");
		guestList.add("Dave");

		System.out.println("####################");
		System.out.println("Lists are ordered");
		System.out.println("####################");

		for(int i = 0; i < guestList.size(); i++){
			System.out.println( guestList.get(i));
		}

		System.out.println("####################");
		System.out.println("Lists allow duplicates");
		System.out.println("####################");

		guestList.add("Bob");

		for(int i = 0; i < guestList.size(); i++){
			System.out.println( guestList.get(i));
		}

		System.out.println("####################");
		System.out.println("Lists allow elements to be inserted in the middle");
		System.out.println("####################");

		int middleListIndex = (guestList.size() / 2) + 1;

		guestList.add(middleListIndex, "Plus One");

		for(int i = 0; i < guestList.size(); i++){
			System.out.println( guestList.get(i));
		}

		System.out.println("####################");
		System.out.println("Lists allow elements to be removed by index");
		System.out.println("####################");

		guestList.remove(3);

		for(int i = 0; i < guestList.size(); i++){
			System.out.println( guestList.get(i));
		}

		System.out.println("####################");
		System.out.println("Find out if something is already in the List");
		System.out.println("####################");

		boolean jenInList = guestList.contains("Jen");

		if(jenInList){
			System.out.println("Uh oh, don't invite Barb");
		}else{
			System.out.println("All good");
		}

		System.out.println("####################");
		System.out.println("Find index of item in List");
		System.out.println("####################");

		int daveSeatNumber = (guestList.indexOf("Dave") + 1);
		System.out.println("Dave is in chair #: " + daveSeatNumber);

		int bobSeatNumber = ( guestList.indexOf("Bob") + 1);
		System.out.println("Bob is in chair #: " + bobSeatNumber);

		for(int i = 0; i < guestList.size(); i++){
			if( guestList.get(i).equals("Bob")){
				System.out.println("There is a Bob in seat #: " + (i+1));
			}
		}

		int bobCounter = 0;

		/** The For Each Loop: We don't care about index, only each and every member of collection **/
		for(String guest : guestList){
			if(guest.equals("Bob")){
				bobCounter++;
			}
		}

		System.out.println("There is/are " + bobCounter + " Bob('s) in the list");

		System.out.println("####################");
		System.out.println("Lists can be turned into an array");
		System.out.println("####################");

		String[] fixedGuestArray = guestList.toArray(new String[0]);

		for(int i = 0; i < fixedGuestArray.length; i++){
			System.out.println(fixedGuestArray[i]);
		}

		System.out.println("####################");
		System.out.println("Lists can be sorted");
		System.out.println("####################");

		Collections.sort(guestList);

		System.out.println( guestList );

		for(int i = 0; i < guestList.size(); i++){
			System.out.println(guestList.get(i));
		}

		System.out.println("####################");
		System.out.println("Lists can be reversed too");
		System.out.println("####################");

		Collections.reverse(guestList);

		for(int i = 0; i < guestList.size(); i++){
			System.out.println(guestList.get(i));
		}


		System.out.println("####################");
		System.out.println("       FOREACH");
		System.out.println("####################");
		System.out.println();

		/** Read as: For each String, which I shall refer to as 'guest',
		         in my guestList collection of strings, print the guest **/

		for(String guest : guestList){
			System.out.println("Mail Invite and raffle ticket to " + guest);
		}

	}
}
