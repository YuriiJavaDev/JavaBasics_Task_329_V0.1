package com.yurii.pavlenko.app;

import com.yurii.pavlenko.device.gadgets.Phone;

/**
 * Entry point for testing the smart home device control.
 */
public class SmartHomeLauncherApp {

    public static void main(String[] args) {
        // Instantiate the specific device
        Phone phone = new Phone();

        // Trigger the unique 'turn on' behavior
        phone.turnOn();

        // Trigger the universal 'turn off' behavior from the base class
        phone.turnOff();
    }
}