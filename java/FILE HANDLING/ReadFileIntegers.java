import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ReadFileIntegers {
    public static void main(String[] args) {
        // Specify the file path
        String filePath = "input.txt";

        try {
            // Create a File object to represent the file
            File file = new File(filePath);

            // Create a Scanner object to read from the file
            Scanner scanner = new Scanner(file);

            // Read integers from the file until there are no more integers
            while (scanner.hasNextInt()) {
                int number = scanner.nextInt();
                System.out.println("Read integer: " + number);
            }

            // Close the scanner
            scanner.close();
        } catch (FileNotFoundException e) {
            // Handle file not found exception
            System.err.println("File not found: " + e.getMessage());
        }
    }
}
