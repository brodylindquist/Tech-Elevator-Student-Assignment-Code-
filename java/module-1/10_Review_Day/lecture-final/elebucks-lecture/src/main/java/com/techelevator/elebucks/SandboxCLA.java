package com.techelevator.elebucks;

import java.util.Scanner;

public class SandboxCLA {



    public static void main(String[] args) {

        Scanner userInput = new Scanner(System.in);

        System.out.println("*********************");
        System.out.println("  LUNCH ORDER SYS    ");
        System.out.println("*********************");

        System.out.print("What would you like to eat: ");
        String order = userInput.nextLine();

        int orderLength = order.length();

        if(orderLength > 10){
            System.out.println("WOW, That's a mouthful");
        }

        if(order.equalsIgnoreCase("nothing")){
            System.out.println("Fine, be that way");
        }

        System.out.println("That sounds yummy, I want a " + order + " too!");

        System.out.print("How many people want to go with you already: ");

        String peopleCountString = userInput.nextLine();
        int peopleCountInt = Integer.parseInt(peopleCountString);

        if(peopleCountInt > 3){
            System.out.println("Sorry, out of room, next time, later");
        }
        if(peopleCountInt<=2){
            System.out.println("Fine, there's room for one more :(");
        }

    }

}
