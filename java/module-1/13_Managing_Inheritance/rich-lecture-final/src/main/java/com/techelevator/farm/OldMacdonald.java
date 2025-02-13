package com.techelevator.farm;

import java.util.ArrayList;
import java.util.List;

public class OldMacdonald {
	public static void main(String[] args) {

		List<Singable> singableThings = new ArrayList<>();

		Cow c1 = new Cow();
		Chicken ck1 = new Chicken();
		Pig p1 = new Pig();
		Tractor t1 = new Tractor();
		Cat ct1 = new Cat("Oscar", "Meow");

		BarnCat bc1 = new BarnCat();

		//Marking FarmAnimal as abstract keeps \/this\/ from happening
		// .: Marking a class as Abtract is a design tool!

		//FarmAnimal fa = new FarmAnimal("What is that!", "Beep boop beep");

		singableThings.add(c1);
		singableThings.add(ck1);
		singableThings.add(p1);
		singableThings.add(t1);
		singableThings.add(ct1);
		//singableThings.add(fa);
		//singableThings.add(bc1);


		ct1.sleep(true);
		p1.sleep(true);

		for (Singable singable : singableThings) {
			String name = singable.getName();
			String sound = singable.getSound();
			System.out.println("Old MacDonald had a farm, ee, ay, ee, ay, oh!");
			System.out.println("And on his farm he had a " + name
					+ ", ee, ay, ee, ay, oh!");
			System.out.println("With a " + sound + " " + sound + " here");
			System.out.println("And a " + sound + " " + sound + " there");
			System.out.println("Here a " + sound + " there a " + sound
					+ " everywhere a " + sound + " " + sound);
			System.out.println();

			if(singable instanceof BarnCat){
				((BarnCat)singable).hunt();
			}
		}

		List<Sellable> sellableThings = new ArrayList<>();

		sellableThings.add(c1);
		sellableThings.add(p1);
		sellableThings.add( new Egg());


		for (Sellable sellable : sellableThings) {
			System.out.println("Step right up and get your " + sellable.getName());
			System.out.println("Only $" + sellable.getPrice());
		}

		System.out.println("************");
		System.out.println("FEEDING TIME");
		System.out.println("************");

		for (Singable thing : singableThings){

			if(thing instanceof FarmAnimal){
				System.out.println(
						((FarmAnimal)thing).eat()
				);
			}else{
				System.out.println("You can't feed a " + thing.getName());
			}

		}
	}
}