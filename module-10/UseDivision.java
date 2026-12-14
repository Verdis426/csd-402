/*
 * Name: Verdis Moorer
 * Course: CSD-402
 * Assignment: Module 10
 * Date: December 13, 2026
 * Description: Tests the InternationalDivision and
 * DomesticDivision classes by creating and displaying
 * two instances of each class.
 */

public class UseDivision {

    public static void main(String[] args) {

        // Create two international divisions
        InternationalDivision international1 =
            new InternationalDivision(
                "London Operations", 1001,
                "United Kingdom", "English");

        InternationalDivision international2 =
            new InternationalDivision(
                "Tokyo Operations", 1002,
                "Japan", "Japanese");

        // Create two domestic divisions
        DomesticDivision domestic1 =
            new DomesticDivision(
                "Tampa Operations", 2001, "Florida");

        DomesticDivision domestic2 =
            new DomesticDivision(
                "Atlanta Operations", 2002, "Georgia");

        // Display all four divisions
        System.out.println("Company Division Information");
        System.out.println("============================");
        System.out.println();

        international1.display();
        international2.display();
        domestic1.display();
        domestic2.display();
    }
}
