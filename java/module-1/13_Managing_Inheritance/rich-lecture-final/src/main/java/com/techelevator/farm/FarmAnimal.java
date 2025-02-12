package com.techelevator.farm;

public abstract class FarmAnimal implements Singable {
	private String name;
	private String sound;
	private boolean isSleeping = false;

	public String getName( ) {
		return name;
	}
	public final String getSound( ) {

		return (isSleeping) ? "Zzzzzzzz" : this.sound;

	}

	public boolean isSleeping(){
		return isSleeping;
	}

	public FarmAnimal(String name, String sound) {
		this.name = name;
		this.sound = sound;
	}

	public abstract String eat();

	public void sleep(boolean isSleeping){
		this.isSleeping = isSleeping;
	}

}