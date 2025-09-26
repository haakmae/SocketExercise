// src/main/java/org/edu/ntnu/bidata/socket/SmartTVLogic.java
package org.edu.ntnu.bidata.socket;

/**
 * Pure logic class for Smart TV functionality.
 * No dependencies on communication or other classes.
 */
public class SmartTVLogic {
    private boolean isOn = false;
    private final int numberOfChannels;
    private int currentChannel = 1;

    /**
     * Constructs a SmartTVLogic with a given number of channels.
     * @param numberOfChannels Number of available channels (must be >= 1)
     */
    public SmartTVLogic(int numberOfChannels) {
        if (numberOfChannels < 1) {
            throw new IllegalArgumentException("Number of channels must be at least 1.");
        }
        this.numberOfChannels = numberOfChannels;
    }

    /** Turns the TV on. */
    public void turnOn() {
        isOn = true;
    }

    /** Turns the TV off. */
    public void turnOff() {
        isOn = false;
    }

    /** Returns true if the TV is on. */
    public boolean isOn() {
        return isOn;
    }

    /** Returns the number of channels. */
    public int getNumberOfChannels() {
        return numberOfChannels;
    }

    /** Returns the current channel. */
    public int getChannel() {
        return currentChannel;
    }

    /**
     * Sets the current channel.
     * @param channel Channel number to set (1-based)
     * @return true if successful, false if TV is off or channel is invalid
     */
    public boolean setChannel(int channel) {
        if (!isOn) return false;
        if (channel < 1 || channel > numberOfChannels) return false;
        currentChannel = channel;
        return true;
    }
}