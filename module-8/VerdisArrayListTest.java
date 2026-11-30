/*
 * Name: Verdis Moorer
 * Course: CSD-402
 * Assignment: Module 8 - ArrayList
 * Date: November 29, 2026
 * Description: Accepts integers from the user and
 * returns the largest value in an ArrayList.
 */

import java.util.ArrayList;
import java.util.Scanner;

public class VerdisArrayListTest {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.println("Enter integers (enter 0 to stop):");

        int number;

        // Accept integers until 0 is entered.
        // The value 0 is also added to the ArrayList.
        do {
            System.out.print("Enter an integer: ");
            number = input.nextInt();
            numbers.add(number);
        } while (number != 0);

        // Display the ArrayList and its largest value.
        System.out.println("\nArrayList: " + numbers);
        System.out.println("Largest value: " + max(numbers));

        // Additional testing.
        System.out.println("\n--- Additional Method Tests ---");

        ArrayList<Integer> testList = new ArrayList<>();
        testList.add(15);
        testList.add(42);
        testList.add(8);
        testList.add(0);

        System.out.println("Test 1: " + testList);
        System.out.println("Expected: 42");
        System.out.println("Actual: " + max(testList));

        // Test an empty ArrayList.
        ArrayList<Integer> emptyList = new ArrayList<>();

        System.out.println("\nTest 2: " + emptyList);
        System.out.println("Expected: 0");
        System.out.println("Actual: " + max(emptyList));

        // Test an ArrayList containing negative integers.
        ArrayList<Integer> negativeList = new ArrayList<>();
        negativeList.add(-10);
        negativeList.add(-3);
        negativeList.add(-25);

        System.out.println("\nTest 3: " + negativeList);
        System.out.println("Expected: -3");
        System.out.println("Actual: " + max(negativeList));

        input.close();
    }

    /**
     * Returns the largest integer in an ArrayList.
     *
     * @param list the ArrayList containing integers
     * @return the largest integer, or 0 if the list is empty
     */
    public static Integer max(ArrayList list) {

        if (list.isEmpty()) {
            return 0;
        }

        Integer largest = (Integer) list.get(0);

        for (int i = 1; i < list.size(); i++) {
            Integer current = (Integer) list.get(i);

            if (current > largest) {
                largest = current;
            }
        }

        return largest;
    }
}
