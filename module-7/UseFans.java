
import java.util.ArrayList;
import java.util.Collection;

/**
 * File: UseFans.java
 * Course: CSD-402
 * Module: 7
 * Description: Creates a collection of Fan objects
 * and displays their information without using
 * the toString() method.
 */
public class UseFans {

    // Display information for a single Fan
    public static void displayFan(Fan fan) {
        System.out.println("Fan Speed: " + fan.getSpeed());
        System.out.println("Fan On: " + fan.isOn());
        System.out.println("Fan Radius: " + fan.getRadius());
        System.out.println("Fan Color: " + fan.getColor());
        System.out.println("---------------------------");
    }

    // Display information for a collection of Fans
    public static void displayFans(Collection<Fan> fans) {
        int fanNumber = 1;

        for (Fan fan : fans) {
            System.out.println("Fan #" + fanNumber);
            displayFan(fan);
            fanNumber++;
        }
    }

    // Main method to test Fan objects
    public static void main(String[] args) {

        // Create a collection of Fan instances
        Collection<Fan> fans = new ArrayList<>();

        // Add Fan objects with different settings
        fans.add(new Fan());
        fans.add(new Fan(Fan.SLOW, true, 8, "Blue"));
        fans.add(new Fan(Fan.MEDIUM, true, 10, "Red"));
        fans.add(new Fan(Fan.FAST, true, 12, "Black"));
        fans.add(new Fan(Fan.STOPPED, false, 6, "White"));

        // Display all Fans in the collection
        System.out.println("MODULE 7 - FAN COLLECTION");
        System.out.println("===========================");
        displayFans(fans);

        // Display a single Fan
        System.out.println("SINGLE FAN DISPLAY");
        System.out.println("===========================");
        Fan singleFan = new Fan(Fan.FAST, true, 15, "Green");
        displayFan(singleFan);
    }
}


