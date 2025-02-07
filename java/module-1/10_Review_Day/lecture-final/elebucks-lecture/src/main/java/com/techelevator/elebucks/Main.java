package com.techelevator.elebucks;

import com.techelevator.elebucks.models.CoffeeMachine;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private List<CoffeeMachine> coffeeBar = new ArrayList<>();
    private Scanner userInput = new Scanner(System.in);

    public static void main(String[] args) {

        Main app = new Main();
        app.run();


    }

    public void run(){
        System.out.println("**************************************");
        System.out.println("Hello, Welcome to Elebuck's OS Portal!");
        System.out.println("**************************************\n");

        String userMenuSelection = "";

        while(!userMenuSelection.equalsIgnoreCase("X")) {

            System.out.print("Please make a selection: ");

            userMenuSelection = userInput.nextLine();

            if(userMenuSelection.equalsIgnoreCase("1")){
                initializeCoffeeBar();
            }
            if(userMenuSelection.equalsIgnoreCase("2")){
                reportStatus();
            }
            if(userMenuSelection.equalsIgnoreCase("3")){
                offerCoupon();
            }

        }

    }

    public void initializeCoffeeBar(){

        System.out.print( "How many Coffee Stations do you need?: ");

        Integer machineCount = Integer.parseInt( userInput.nextLine());

        System.out.println("Initializing " + machineCount + " Coffee Station(s)");

        System.out.print("\nWhat is your franchise name?: ");
        String franchiseName = userInput.nextLine();

        System.out.println(franchiseName + " has " + machineCount + " stations open.");

        for(int i = 0; i < machineCount; i++){
            coffeeBar.add(new CoffeeMachine(franchiseName + (i+1), "Bob Roast"));
        }
    }

    public void offerCoupon(){
        System.out.println("Woohoo, 10% off at all " + coffeeBar.size() + " stations!");
    }

    public void reportStatus(){
        for(CoffeeMachine cm : coffeeBar){

            System.out.println(cm.getMachineName() +"|"+cm.getWaterLevel()+"|"+cm.getBeanLevel());

        }
    }

}