import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class FileSeparator {
    public static void main(String[] args) {
        try {
            Scanner input = new Scanner(new File("numbers.txt"));
            PrintWriter evenWriter = new PrintWriter("even.txt");
            PrintWriter oddWriter = new PrintWriter("odd.txt");

            while (input.hasNextInt()) {
                int num = input.nextInt();
                if (num % 2 == 0) {
                    evenWriter.print(num + " ");
                } else {
                    oddWriter.print(num + " ");
                }
            }

            input.close();
            evenWriter.close();
            oddWriter.close();

        } catch (FileNotFoundException e) {
            System.out.println("Error processing files.");
            return;
        }

        System.out.print("Even File: ");
        try (Scanner evenScanner = new Scanner(new File("even.txt"))) {
            while (evenScanner.hasNext()) {
                System.out.print(evenScanner.next() + " ");
            }
        } catch (FileNotFoundException e) {}
        System.out.println();

        System.out.print("Odd File: ");
        try (Scanner oddScanner = new Scanner(new File("odd.txt"))) {
            while (oddScanner.hasNext()) {
                System.out.print(oddScanner.next() + " ");
            }
        } catch (FileNotFoundException e) {}
        System.out.println();
    }
}