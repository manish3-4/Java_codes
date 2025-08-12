import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

public class filehandle {
    public static void main(String args[]){
        try{
            File obj = new File("manis.txt");

            if(obj.createNewFile()){
                System.out.println("File Created");
            }
        }
        catch(Exception e){
            System.out.println("An error");
            e.printStackTrace();
        }

    

        try{
            FileReader mywriter = new FileReader("manis.txt");
            BufferedReader reader = new BufferedReader(mywriter);
            String str = reader.read();
            System.out.println(str);
            mywriter.close();
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}
