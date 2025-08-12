import java.util.Scanner;
public class fac {
    public static void main(String[] args) {
        Scanner n = new Scanner(System.in);
        int num = n.nextInt();

        for(int i=1; i<=num; i++){
            if(num%i == 0)
            {
                System.out.println(i);
            }
        }
        n.close();
    }
    
}