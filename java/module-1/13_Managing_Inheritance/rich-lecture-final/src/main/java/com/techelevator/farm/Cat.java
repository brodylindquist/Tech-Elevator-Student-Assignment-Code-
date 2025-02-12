package com.techelevator.farm;

public final class Cat extends FarmAnimal{

    public Cat(){
        super("Cat", "Meow");
    }

    public Cat(String name, String sound){
        super(name, sound);
    }

    @Override
    public String eat(){
        return "meowrrrr";
    }

/*    @Override
    public String getSound(){
        return "Grrrrowl";
    }*/

}
