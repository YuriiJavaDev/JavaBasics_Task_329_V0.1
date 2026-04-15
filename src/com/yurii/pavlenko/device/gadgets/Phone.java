package com.yurii.pavlenko.device.gadgets;

import com.yurii.pavlenko.device.Device;

/**
 * A concrete smart phone implementation.
 */
public class Phone extends Device {

    /**
     * Implementing the specific startup logic for a phone.
     */
    @Override
    public void turnOn() {
        System.out.println("Phone on.");
    }
}