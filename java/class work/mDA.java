import java.util.Scanner;
public class mDA {
    public static void main(String[] args){
        Scanner name = new Scanner(System.in);
        System.out.println("enter the no. of rows and cols");
        int row =Integer.parseInt(name.nextLine());
        int col =Integer.parseInt(name.nextLine());
        int[][] arr = new int[row][col];

        for(int i=0; i<row; i++){
            for(int j=0; j<col; j++){
                arr[i][j] = name.nextInt();
            }
        }


        int[][] trans = new int[row][col];
        for(int i=0; i<row; i++){
            for(int j=0; j<col; j++){
                trans[j][i] = arr[i][j];
            }
        }

        int[][] mul = new int[row][col];
        for(int i=0; i<row; i++){
            for(int j=0; j<col; j++){
                for(int k=0; k<row; k++)
                mul[i][j] += trans[k][j] * arr[i][k];
            }
        }

        System.out.println("Matrix is:");
        
        for(int i=0; i<row; i++){
            for(int j=0; j<col; j++){
               System.out.print(mul[i][j]+" ");
            }
            System.out.println();
        }
        name.close();
    }
}
