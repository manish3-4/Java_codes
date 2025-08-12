import java.util.Scanner;
public class main {
    public static void Main(String[] args){
        Scanner num = new Scanner(System.in);
        System.out.println("Enter the name: ");
        String name = num.nextLine();
        System.out.println("Enter the age:");
        int age = num.nextInt();
        System.out.println("name is: "+ name);
        System.out.println("age is: "+age);
        num.close();
    }
}


