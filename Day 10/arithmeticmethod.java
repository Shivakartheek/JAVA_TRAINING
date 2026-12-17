import java.util.Scanner;
public class arithmeticmethod {
     static int add(int a, int b) {
        return a + b;
    }
    static int sub(int a, int b) {
        return a - b;
    }
    static int mul(int a, int b) {
        return a * b;
    }
    static double div(int a, int b) {
        return (double) a / b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number:");
        int a = sc.nextInt();
        System.out.print("Enter second number:");
        int b = sc.nextInt();
        System.out.println("SUM:"+add(a, b));
        System.out.println("Difference:"+sub(a, b));
        System.out.println("product:"+mul(a, b));
        System.out.println("Division:"+div(a, b));
        sc.close();
    }
}
