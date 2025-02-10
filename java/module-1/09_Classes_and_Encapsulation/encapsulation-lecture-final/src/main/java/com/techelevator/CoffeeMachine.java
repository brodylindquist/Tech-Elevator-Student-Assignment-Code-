package com.techelevator;

public class CoffeeMachine {

    public static final int DEFAULT_WATER_LEVEL = 10;
    public static final int DEFAULT_BEAN_LEVEL = 10;

    public static int count = 0;

    private int waterLevel = DEFAULT_WATER_LEVEL;
    private int beanLevel = DEFAULT_BEAN_LEVEL;

    private String roastName = "Medium";
    private String machineName = "Brew-O-matic";

    public String getMachineName(){
        return machineName;
    }

    public String getRoastName(){
        return roastName;
    }

    public void setRoastName(String roastName){
        // Ideally we would have some validation logic to make
        //      sure the roastName param is a valid name
        this.roastName = roastName;
    }

    public CoffeeMachine(){
        CoffeeMachine.count += 1;
    }

    public CoffeeMachine(String machineName,String roastName){

        this();

        this.roastName = roastName;
        this.machineName = machineName;
    }


    public void brew(){

        if(this.waterLevel > 0 && this.beanLevel >0){
            waterLevel--;
            beanLevel--;

            System.out.println("Burble Burble, Drip Drip, Mmmmmm");
        }else {
            System.out.println("Sorry, no gots");
        }

    }



}
