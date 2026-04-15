package com.yurii.pavlenko.device;

/**
 * Abstract blueprint for all smart home devices.
 */
public abstract class Device {

    /**
     * Abstract method: each device has a unique startup sequence.
     */
    public abstract void turnOn();

    /**
     * Concrete method: all devices follow the same shutdown algorithm.
     */
    public void turnOff() {
        System.out.println("Device off.");
    }
}