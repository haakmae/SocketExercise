package org.edu.ntnu.bidata.socket;

public class SmartTV {
    private boolean isOn = false;
    private final int channelCount;
    private int currentChannel = 1;

    public SmartTV(int channelCount) {
        this.channelCount = channelCount;
    }

    public boolean isOn() {
        return isOn;
    }

    public void turnOn() {
        isOn = true;
    }

    public void turnOff() {
        isOn = false;
    }

    public int getChannelCount() {
        return channelCount;
    }

    public int getCurrentChannel() {
        return currentChannel;
    }

    public boolean setChannel(int channel) {
        if (isOn && channel >= 1 && channel <= channelCount) {
            currentChannel = channel;
             return true;
          }
          return false; // Indicate failure
      }
  }