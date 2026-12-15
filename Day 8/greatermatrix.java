import java.util.Scanner;
public class greatermatrix {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter row:");
        int r=sc.nextInt();
        System.out.print("Enter column:");
        int c=sc.nextInt();
        int[][] arr =new int[r][c];
        System.out.println("Enter the Elements:");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        int max=arr[0][0];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if(arr[i][j]>max){
                    max=arr[i][j];
                }
            }
        }
        int secondmax=arr[0][0];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if(arr[i][j]<max && arr[i][j]>secondmax){
                    secondmax=arr[i][j];
                }
            }
        }
        System.out.println("Largest Element= "+max);
        System.out.println("2ndLargest Element= "+secondmax);

        sc.close();
    }
}
