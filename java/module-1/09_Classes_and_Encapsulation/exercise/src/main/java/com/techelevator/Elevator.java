package com.techelevator;

public class Elevator {

    private int currentFloor = 1;
    private int numberOfFloors;
    private boolean isDoorOpen = false;

    public int getCurrentFloor() {
        return currentFloor;
    }
    public int getNumberOfFloors() {
        return numberOfFloors;
    }
    public boolean isDoorOpen() {
        return isDoorOpen;
    }

    public Elevator(int numberOfFloors){
        this.numberOfFloors = numberOfFloors;
    }

    public void openDoor(){
        isDoorOpen = true;
    }
    public void closeDoor(){
        isDoorOpen = false;
    }
    public void goUp(int desiredFloor){
        if (!isDoorOpen) {
            currentFloor = Math.min(numberOfFloors, Math.max(desiredFloor, currentFloor));
        }
    }
    public void goDown(int desiredFloor){
        if (!isDoorOpen) {
            currentFloor = Math.max(1, Math.min(desiredFloor, currentFloor));
        }
    }

}
