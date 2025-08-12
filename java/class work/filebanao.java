import java.io.File;
import java.io.IOException;

public class filebanao {
    public static void main(String args[]){
        try{
            File obj = new File("Filebangayi.txt");
            if(obj.createNewFile()){
                System.out.println("File ban gayi dost");
            }else{
                System.out.println("File pehle se hi bani h dost");;
            }
        }catch(IOException e){
            System.out.println("Error aa gya dost");
            e.printStackTrace();
        }
    } 
    
}