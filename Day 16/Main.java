import java.io.*;
public class Main {
    public static void main(String[] args) {
        try{
            FileReader file= new FileReader("text.txt");
            System.out.println("File opend.");
        }
        catch(IOException e){
            System.out.println("file not found");
        }
    }
}
