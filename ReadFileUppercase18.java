package java20marks;


//File: ReadFileUppercase.java
import java.io.*;

public class ReadFileUppercase18 {
 public static void main(String[] args) {
     String fileName = "abe.txt"; // File to be read

     try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
         String line;

         System.out.println("Contents of " + fileName + " in UPPERCASE:\n");

         while ((line = br.readLine()) != null) {
             System.out.println(line.toUpperCase());
         }

     } catch (FileNotFoundException e) {
         System.out.println("File not found: " + fileName);
     } catch (IOException e) {
         System.out.println("Error reading file: " + e.getMessage());
     }
 }
}
