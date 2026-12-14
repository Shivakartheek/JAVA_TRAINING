import java.util.Scanner;
public class Multiuserinput {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter no of Block:");
        int b=sc.nextInt();
        System.out.print("Enter no of rows:");
        int r=sc.nextInt();
        System.out.print("Enter no of Columns:");
        int c=sc.nextInt();
        int[][][] arr=new int[b][r][c];
        System.out.println("Enter the array elements:");
        for(int i=0;i<b;i++){
            for(int j=0;j<r;j++){
                for(int k=0;k<c;k++){
                    arr[i][j][k]=sc.nextInt();
                }
            }System.out.println();
        }
        //printing array element
        System.out.println("Array Elements:");
         for(int i=0;i<b;i++){
            for(int j=0;j<r;j++){
                for(int k=0;k<c;k++){
                    System.out.print(arr[i][j][k]+" ");
                }System.out.println();
            }System.out.println();
        }sc.close();
    }
}
