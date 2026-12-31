import java.util.Scanner;
import java.util.function.BiFunction;
public class lambdamul {
     public static void main(String[] args) {
        BiFunction<Integer,Integer,Integer> Mul=(a,b)->a*b;
        int result=Mul.apply(10, 20);
        System.out.println("product: "+result);
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter 1st num:");
        int a= sc.nextInt();
        System.out.print("Enter 2nd num:");
        int b= sc.nextInt();
        int res1=Mul.apply(a,b);
        System.out.println("product: "+res1);
    }
}
