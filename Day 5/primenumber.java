
import java.util.Scanner;
public class primenumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the Number :");
        int n= sc.nextInt();
        boolean isprime=true;
        if(n<=1){
            isprime = false;
        }
        else{
            for(int i=2;i<=n-1;i++){
                if(n%i==0){
                    isprime=false;
                    break;
                }
            }
        }
        if(isprime){
            System.out.println(n+" Is an prime number.");
        }
        else{
            System.out.println(n+" Is not an prime number.");
        }
        sc.close();
    }
}
