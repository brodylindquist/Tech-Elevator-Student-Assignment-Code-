//Package Declaration
package com.techelevator.elebucks.models;

//Imports

//Class Declaration
public class CoffeeMachine {

    //region Class Variables - aka: Statics
    public static final int DEFAULT_WATER_LEVEL = 10;
    public static final int DEFAULT_BEAN_LEVEL = 10;
    public static final int DEFAULT_SERVING_SIZE = 1;

    public static int count = 0;
    //endregion

    //region Instance Variables
    private int waterLevel = DEFAULT_WATER_LEVEL;
    private int beanLevel = DEFAULT_BEAN_LEVEL;

    private String roastName = "Medium";
    private String machineName = "Brew-O-matic";
    private boolean isOn = false;

    //endregion

    //region Accessors - Getters & Setters
    public int getWaterLevel(){
        return this.waterLevel;
    }

    public int getBeanLevel(){
        return this.beanLevel;
    }

    public String getMachineName(){
        return this.machineName;
    }

    public String getRoastName(){
        return this.roastName;
    }

    public void setRoastName(String roastName){
        this.roastName = roastName;
    }

    //endregion

    //region Derived Properties
    //endregion

    //region Ctors - Constructors
    public CoffeeMachine(){
        CoffeeMachine.count += 1;
        this.isOn = true;
    }

    public CoffeeMachine(String machineName,String roastName){
        this();

        this.roastName = roastName;
        this.machineName = machineName;
    }

    //endregion

    //region Methods: Private then Protected then Public

    public void brew(){
        this.brew(DEFAULT_SERVING_SIZE);
    }

    public void brew(int servingSize){
        if(this.waterLevel >= servingSize && this.beanLevel >= servingSize){
            waterLevel -= servingSize;
            beanLevel -= servingSize;

            System.out.println("Burble Burble, Drip Drip, Mmmmmm");
        }else {
            System.out.println("Sorry, no gots");
        }
    }

    public void powerOn(){
        if(!isOn){
            this.isOn = true;
            CoffeeMachine.count += 1;
        }
    }

    public void powerOff(){
        if(isOn) {
            this.isOn = false;
            CoffeeMachine.count -= 1;
        }
    }

    //endregion

    //Object Override Methods: .equals(), .toString(), .hashCode()

}