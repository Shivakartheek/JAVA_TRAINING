import java.util.Scanner;
public class matrixTranspose {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter no of rows:");
        int r=sc.nextInt();
        System.out.print("Enter no of columns:");
        int c=sc.nextInt();
        int[][] arr=new int[r][c];
        int[][] transpose=new int[c][r];
        //get element
        System.out.println("Enter the elements:");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        //transpose
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                transpose[j][i]=arr[i][j];
            }
        }
        System.out.println("transposed matrix:");
        for(int i=0;i<c;i++){
            for(int j=0;j<r;j++){
                System.out.print(transpose[i][j]+" ");
            }System.out.println();
        }
        sc.close();
    }
    
}
