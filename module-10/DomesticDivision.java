/*
 * Name: Verdis Moorer
 * Course: CSD-402
 * Assignment: Module 10
 * Date: December 13, 2026
 * Description: Represents a domestic division
 * with a state location.
 */

public class DomesticDivision extends Division {

    // Instance field
    private String state;

    // Constructor requiring all fields
    public DomesticDivision(String divisionName,
            int accountNumber, String state) {

        super(divisionName, accountNumber);
        this.state = state;
    }

    // Implements the abstract display method
    @Override
    public void display() {
        System.out.println("Domestic Division");
        System.out.println("Division Name: " + divisionName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("State: " + state);
        System.out.println();
    }
}
