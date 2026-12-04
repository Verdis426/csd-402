
/*
 * Name: Verdis Moorer
 * Course: CSD-402
 * Assignment: Module 9 - Program 1
 * Date: December 3, 2026
 * Description: Demonstrates ArrayList, exception handling,
 * autoboxing, and auto-unboxing using user input.
 */

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListExceptionTest {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create an ArrayList containing 10 Strings.
        ArrayList<String> fruits = new ArrayList<>();

        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Strawberry");
        fruits.add("Grapes");
        fruits.add("Pineapple");
        fruits.add("Watermelon");
        fruits.add("Mango");
        fruits.add("Peach");
        fruits.add("Blueberry");

        // Display the collection using a for-each loop.
        System.out.println("Fruit Collection:");

        int count = 1;

        for (String fruit : fruits) {
            System.out.println(count + ". " + fruit);
            count++;
        }

        // Request String input from the user.
        System.out.print("\nWhich element would you like to see again (1-10)? ");

        String userInput = input.nextLine();

        try {
            // Convert String to int and perform autoboxing.
            Integer selection = Integer.parseInt(userInput);

            // Auto-unboxing and conversion to ArrayList index.
            int index = selection - 1;

            // Display the selected element.
            System.out.println("Selected element: " + fruits.get(index));

        } catch (IndexOutOfBoundsException | NumberFormatException e) {

            System.out.println("Exception thrown: Out of Bounds");
        }

        input.close();
    }
}

