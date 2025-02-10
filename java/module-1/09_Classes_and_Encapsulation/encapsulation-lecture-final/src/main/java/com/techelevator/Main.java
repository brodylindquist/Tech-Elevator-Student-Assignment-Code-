package com.techelevator;

public class Main {
    public static void main(String[] args) {

        System.out.println("Hi");

        System.out.println("\n*******************");
        System.out.println("   Hello world!");
        System.out.println("Welcome to Elebucks");
        System.out.println("*******************\n");

        System.out.println("By default, every Coffee Machine starts with " + CoffeeMachine.DEFAULT_WATER_LEVEL +
                " water and " + CoffeeMachine.DEFAULT_BEAN_LEVEL + " beans" );


        System.out.println("**********************************************************************");
        System.out.println("There are currently " + CoffeeMachine.count + " machines in operation");
        System.out.println("**********************************************************************");

        CoffeeMachine machine1 = new CoffeeMachine("Machine One", "Columbian");

        CoffeeMachine machine2 = new CoffeeMachine();
        machine2.setRoastName("Light");


        System.out.println( machine1.getMachineName() + " is offering " + machine1.getRoastName() );
        System.out.println( machine2.getMachineName() + " is offering " + machine2.getRoastName() );

        System.out.println("*** PROCESSING ORDERS ***");

        for(int i = 0; i<12 ; i++){

            machine1.brew();

        }

        System.out.println("**********************************************************************");
        System.out.println("There are currently " + CoffeeMachine.count + " machines in operation");
        System.out.println("**********************************************************************");

        System.out.println("Bye");
    }
}