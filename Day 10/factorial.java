import java.util.Scanner;

public class factorial {
    static int Factorial(int n){
        if(n==0 || n==1){
            return 1;
        }
        return n* Factorial(n-1);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number:");
        int num=sc.nextInt();
        int result=Factorial(num);
        System.out.println(result);
        sc.close();
    }
}
