import java.util.Scanner;
import java.util.function.Function;
public class lambdaqube {
    public static void main(String[] args) {
        Function<Integer,Integer> calc=num->{
            int sq=num*num*num;
            return sq;
        };
        int res=calc.apply(5);
        System.out.println(res);
        System.out.println("enter number:");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int res1=calc.apply(a);
        System.out.println(res1);
    }
}
