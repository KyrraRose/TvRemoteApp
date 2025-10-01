package com.pluralsight;

public class TvRemote {
    //the manufacturer name, current channel number, current volume level, and power state
    private String manufacturer,channelName;
    private int channelNumber, volumeLevel;
    private boolean powerState;

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public int getChannelNumber() {
        return channelNumber;
    }

    public void setChannelNumber(int channelNumber) {
        this.channelNumber = channelNumber;
    }

    public int getVolumeLevel() {
        return volumeLevel;
    }

    public void setVolumeLevel(int volumeLevel) {
        this.volumeLevel = volumeLevel;
    }

    public boolean isPowerState() {
        return powerState;
    }

    public void setPowerState(boolean powerState) {
        this.powerState = powerState;
    }

    public TvRemote(){
        this.manufacturer = "";
        this.channelNumber = 0;
        this.volumeLevel = 0;
        this.powerState = false;

    }
    //I have just discovered switches
    public TvRemote(String manufacturer){
        switch(manufacturer){
            case "Samsung":
                this.manufacturer = manufacturer;
                this.channelNumber = 5;
                this.volumeLevel = 25;
                this.powerState = false;
                break;

            case "Sony":
                this.manufacturer = manufacturer;
                this.channelNumber = 8;
                this.volumeLevel = 30;
                this.powerState = false;
               break;

            case "HG":
                this.manufacturer = manufacturer;
                this.channelNumber = 3;
                this.volumeLevel = 20;
                this.powerState = false;
                break;

            default:
                this.manufacturer = manufacturer;
                this.channelNumber = 25;
                this.volumeLevel = 40;
                this.powerState = false;

        }

    }


    public void turnOn(){
        this.setPowerState(true);
        System.out.println("Click! The tv is now on.");
    }
    public void turnOff(){
        this.setPowerState(false);
        System.out.println("Click click! The tv is now off.");
    }
    public void changeChannel(int newChannel){
        this.setChannelNumber(newChannel);
        System.out.println("The channel was switched to channel "+newChannel);
    }
    public void adjustVolume(int newVolume){
        this.setVolumeLevel(newVolume);
        System.out.println("The volume level was changed to "+newVolume);
    }

    public void getChannelName(int channelNumber){
        if (channelNumber == 3){
            channelName ="Discovery";
        }else if (channelNumber == 5){
            channelName = "PBS";
        }else if (channelNumber == 8){
            channelName = "Nicklodeon";
        }else if (channelNumber == 13){
            channelName = "Crunchyroll";
        }else if (channelNumber == 25){
            channelName = "Dropout";
        }else{
            channelName = "Unknown Channel";
        }
        System.out.printf("You're watching the %s channel.",channelName);
    }
    public void getStatus(){
        if (powerState == true){
            System.out.println("== TV Status ==\nPowered ON\nManufacturer: "+this.manufacturer+"Channel Number: "+this.channelNumber+"\nChannel Name: "+this.channelName"\nVolume Level: "+this.volumeLevel);
        }else{
            System.out.println("The TV is not on. Please turn on the TV to get a status.");
        }
    }

}
