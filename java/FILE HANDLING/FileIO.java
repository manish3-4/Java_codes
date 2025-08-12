import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileIO {
    public static void main(String[] args) {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter("data.txt"))){
            writer.write("Hello Anju");
        
        } catch (IOException e) {
            System.err.println("error in writing " + e.getMessage());    

        }

        try(BufferedReader reader = new BufferedReader(new FileReader("data.txt"))) {
            String line;

            while((line =reader.readLine())!= null){
                System.out.println("data from file " + line);
            }
            
        } catch (IOException e) {
            // TODO: handle exception
            System.err.println("Error in reading "+ e.getMessage());

        }
    }
}
