
import java.util.function.Consumer;
import java.util.Scanner;
public class lambdaeven {
    public static void main(String[] args) {
        Consumer<Integer> oddeven=n->{
            if(n%2==0){
                System.out.println("Even");
            }
            else{
                System.out.println("Odd");
            }
        };
        oddeven.accept(2);
        System.out.println("enter number:");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        oddeven.accept(a);
        sc.close();
        
    }
}
