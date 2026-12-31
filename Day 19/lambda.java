import java.util.*;
public class lambda {
    public static void main(String[] args) {
        Runnable r=()->{
            System.out.println("java");
        };
        r.run();
    }
}
