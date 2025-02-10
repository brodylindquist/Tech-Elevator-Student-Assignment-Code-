package com.techelevator;

public class Television {

    private boolean isOn = false;
    private int currentChannel = 3;
    private int currentVolume = 2;

    public boolean isOn(){
        return isOn;
    }
    public int getCurrentChannel() {
        return currentChannel;
    }
    public int getCurrentVolume() {
        return currentVolume;
    }

    public void turnOn(){
        isOn = true;
        currentChannel = 3;
        currentVolume = 2;
    }
    public void turnOff(){
        isOn = false;
    }
    public void changeChannel(int newChannel){
        if (newChannel <= 18 && newChannel >= 3 && isOn){
            currentChannel = newChannel;
        }
    }
    public void channelUp(){
        if (isOn){
            currentChannel = currentChannel == 18 ? 3 : currentChannel+1;
        }
    }
    public void channelDown(){
        if (isOn){
            currentChannel = currentChannel == 3 ? 18 : currentChannel-1;
        }
    }
    public void raiseVolume(){
        if (isOn){
            currentVolume = Math.min(currentVolume+1, 10);
        }
    }
    public void lowerVolume(){
        if (isOn){
            currentVolume = Math.max(currentVolume-1, 0);
        }
    }
}
