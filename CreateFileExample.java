package wiproTechademy;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class CreateFileExample {

    public static void main(String[] args) {

        try {
            // Step 1: Create file if it doesn't exist
            File file = new File("Tech.txt");

            if (file.createNewFile()) {
                System.out.println("File created successfully");
            } else {
                System.out.println("File already exists");
            }

            // Step 2: Append content to the file
            FileWriter writer = new FileWriter(file, true); // true = append mode
            writer.write("\nMy name is Saritha");           // append a new line
            writer.close();

            System.out.println("Content appended to the file.");

            // Step 3: Read file using Scanner (line by line)
            System.out.println("\nReading file using Scanner:");
            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) {
                System.out.println(sc.nextLine());
            }
            sc.close();

            

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
 
 

