import java.util.Scanner;
public class martixsubraction {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter rows:");
        int r=sc.nextInt();
        System.out.print("Enter columns:");
        int c=sc.nextInt();
        int[][] arr1=new int[r][c];
        int[][] arr2=new int[r][c];
        int[][] res=new int[r][c];
        System.out.println("Enter 1st array elements:");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                arr1[i][j]=sc.nextInt();
            }
        }
        System.out.println("Enter 2nd array elements:");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                arr2[i][j]=sc.nextInt();
            }
        }
        //subtraction
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                res[i][j]=arr1[i][j]-arr2[i][j];
            }
        }
        //printing result
        System.out.println("Subtraction of 2 matrix:");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print(res[i][j]+" ");
            }System.out.println();
        }
        sc.close();
    }
    
}
