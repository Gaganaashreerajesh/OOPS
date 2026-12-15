import java.io.*;

public class PROG9 {
    public static void main(String[] args) {
        String fileName="oop-lab.txt";
        try (BufferedWriter writer=new BufferedWriter(new FileWriter(fileName))) {
            writer.write("Java supports object-oriented programming.");
            writer.newLine(); writer.write("File handling example.");
            System.out.println("Data written to "+fileName);
        } catch (IOException e) { System.out.println("Write error: "+e.getMessage()); }
        try (BufferedReader reader=new BufferedReader(new FileReader(fileName))) {
            String line;
            System.out.println("File contents:");
            while ((line=reader.readLine())!=null) System.out.println(line);
        } catch (IOException e) { System.out.println("Read error: "+e.getMessage()); }
    }
}
