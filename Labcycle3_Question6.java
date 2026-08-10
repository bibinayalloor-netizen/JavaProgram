// Name: Bibin Joseph
// Roll No: 25PMC122
// Program: Open a file and display its contents.
//          Handle FileNotFoundException.

import java.io.*;
import java.util.Scanner;

public class Labcycle3_Question6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter file name: ");
            String name = sc.nextLine();

            File file = new File(name);
            Scanner reader = new Scanner(file);

            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }

            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        }
    }
}