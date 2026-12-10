public class unaryop {
    public static void main(String[] args) {
        int a=10;
        System.out.println(+a);
        System.out.println(-a);
        System.out.println("Increment");
        int b=++a;
        System.out.println(a);
        System.out.println(b);
        int x =10;
        int y=x++;
        System.out.println(x);
        System.out.println(y);

        System.out.println("Decrement");
        a=10;
        b=--a;
        System.out.println(a);
        System.out.println(b);
        x =10;
        y=x--;
        System.out.println(x);
        System.out.println(y);
    }
}
