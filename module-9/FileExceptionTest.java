
/*
 * Name: Verdis Moorer
 * Course: CSD-402
 * Assignment: Module 9 - Program 2
 * Date: December 3, 2026
 * Description: Creates a file, appends 10 random integers,
 * and reads and displays the contents of the file.
 */

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

public class FileExceptionTest {

    public static void main(String[] args) {

        File file = new File("data.file");
        Random random = new Random();

        try {
            // Create the file if it does not exist.
            if (file.createNewFile()) {
                System.out.println("File created: data.file");
            } else {
                System.out.println("File already exists.");
            }

            // Open the file in append mode.
            try (FileWriter writer = new FileWriter(file, true)) {

                // Generate and write 10 random integers.
                for (int i = 0; i < 10; i++) {
                    int number = random.nextInt(100) + 1;
                    writer.write(number + " ");
                }
            }

            System.out.println("10 random numbers added successfully.");

            // Reopen the file and display its contents.
            try (Scanner reader = new Scanner(file)) {

                System.out.println("\nContents of data.file:");

                while (reader.hasNextInt()) {
                    System.out.print(reader.nextInt() + " ");
                }

                System.out.println();
            }

        } catch (IOException e) {
            System.out.println("An exception has occurred.");
            System.out.println(e.getMessage());
        }
    }
}

