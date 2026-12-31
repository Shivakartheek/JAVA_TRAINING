import java.util.function.Function;
public class lambda_2 {
    public static void main(String[] args) {
        Function<Integer,Integer> calc=num->{
            int sq=num*num;
            return sq;
        };
        int res=calc.apply(5);
        System.out.println(res);
    }
}
