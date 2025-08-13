import java.io.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("What is the name of the file?");
        String filename = scanner.nextLine();
        System.out.println("What would you like to print to the file?");
        String sentence = scanner.nextLine();

        WordCount wordCounter = new WordCount(filename);
        File file = wordCounter.writeText(sentence);
        if (file != null) {
            int wordCount = wordCounter.countWords(file);
            if (wordCount >= 0) {
                System.out.println(filename + " contains " + wordCount + " words.");
            } else {
                System.out.println("An error occurred while counting words.");
            }
        } else {
            System.out.println("An error occurred while writing to the file.");
        }
    }
}
