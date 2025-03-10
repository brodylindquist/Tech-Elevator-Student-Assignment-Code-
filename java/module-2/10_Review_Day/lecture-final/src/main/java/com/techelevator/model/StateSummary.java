package com.techelevator.model;

public class StateSummary {

    private String stateAbbreviation;
    private Integer avgStatePopulation;
    private Integer avgCityPopulation;
    private int cityCount;
    private double avgParkArea;
    private int parkCount;

    public String getStateAbbreviation() {
        return stateAbbreviation;
    }

    public void setStateAbbreviation(String stateAbbreviation) {
        this.stateAbbreviation = stateAbbreviation;
    }

    public Integer getAvgStatePopulation() {
        return avgStatePopulation;
    }

    public void setAvgStatePopulation(Integer avgStatePopulation) {
        this.avgStatePopulation = avgStatePopulation;
    }

    public Integer getAvgCityPopulation() {
        return avgCityPopulation;
    }

    public void setAvgCityPopulation(Integer avgCityPopulation) {
        this.avgCityPopulation = avgCityPopulation;
    }

    public int getCityCount() {
        return cityCount;
    }

    public void setCityCount(int cityCount) {
        this.cityCount = cityCount;
    }

    public double getAvgParkArea() {
        return avgParkArea;
    }

    public void setAvgParkArea(double avgParkArea) {
        this.avgParkArea = avgParkArea;
    }

    public int getParkCount() {
        return parkCount;
    }

    public void setParkCount(int parkCount) {
        this.parkCount = parkCount;
    }

    @Override
    public String toString() {
        return "The state of " + stateAbbreviation +
                " has a reported population of " + avgStatePopulation +
                " and a average city population of " + avgCityPopulation +
                " based on " + cityCount + " tracked cities " +
                ", with an average recreational area of " + avgParkArea +
                " in the tracked parks (" + parkCount + ").";
    }
}
