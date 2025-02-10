package com.techelevator;

public class Airplane {

    private String planeNumber;
    private int totalFirstClassSeats;
    private int bookedFirstClassSeats = 0;
    private int totalCoachSeats;
    private int bookedCoachSeats = 0;

    public String getPlaneNumber() {
        return planeNumber;
    }
    public int getTotalFirstClassSeats() {
        return totalFirstClassSeats;
    }
    public int getBookedFirstClassSeats() {
        return bookedFirstClassSeats;
    }
    public int getTotalCoachSeats() {
        return totalCoachSeats;
    }
    public int getBookedCoachSeats() {
        return bookedCoachSeats;
    }
    public int getAvailableFirstClassSeats(){
        return totalFirstClassSeats-bookedFirstClassSeats;
    }
    public int getAvailableCoachSeats(){
        return totalCoachSeats-bookedCoachSeats;
    }

    public Airplane(String planeNumber, int totalFirstClassSeats, int totalCoachSeats){
        this.totalCoachSeats = totalCoachSeats;
        this.totalFirstClassSeats = totalFirstClassSeats;
        this.planeNumber = planeNumber;
    }

    public boolean reserveSeats(boolean forFirstClass, int numberOfSeats){
        if (forFirstClass){
            if (getAvailableFirstClassSeats() >= numberOfSeats){
                bookedFirstClassSeats += numberOfSeats;
                return true;
            }
            return false;
        }
        if (getAvailableCoachSeats() >= numberOfSeats){
            bookedCoachSeats += numberOfSeats;
            return true;
        }
        return false;
    }
}
