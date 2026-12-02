import java.io.*;

public class FileOperations {
    public static void main(String[] args) {
        String fileName = "pr11Example.txt";
        File file = new File(fileName);
        FileWriter writer = null;
        FileReader reader = null;
        try {
            if(file.createNewFile()) {
                System.out.println("File created successfully");
            }
            else {
                System.out.println("File already exists");
            }
            writer = new FileWriter(file);
            writer.write("I am writing to a file using FileWriter class in Java.");
            writer.append("\nThis is the second line.");
            writer.close();
            System.out.println("Data written to file successfully");
            reader = new FileReader(file);
            int data;
            System.out.println("Data read from file:");
            while((data = reader.read()) != -1) {
                System.out.print((char)data);
            }
            reader.close();
        }
        catch(IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        //file.delete();
        
    }
}