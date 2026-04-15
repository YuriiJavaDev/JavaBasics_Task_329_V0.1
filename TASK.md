### Imagine you're an engineer creating a smart home control system. Every device in your home has common "on" and "off" commands, but the way they're turned on can be completely different (for example, a phone turns on differently than a light bulb), while turning them off typically follows a universal algorithm.

#### - You need to declare an abstract Device class with an abstract turnOn() method that's specific to each device type. Additionally, add a regular, concrete turnOff() method to Device that will always display "Device off."

#### - Then imagine you're programming your first smart gadget—a mobile phone. Create a Phone class that inherits Device and implement the turnOn() method so that it displays "Phone on."

#### - To test how everything works, create a Phone instance in the main method and then call both methods on it in turn: first turnOn() to see it come to life, and then turnOff() to ensure it turns off correctly.

```java
public class SmartHomeLauncherApp {
    public static void main(String[] args) {
        // Create a "smart" device—a phone
        Phone phone = new Phone();

        // Turn on the phone (the turning on method is specific to each device)
        phone.turnOn();

        // Turn off the device (the same algorithm for all devices)
        phone.turnOff();
    }
}
```
