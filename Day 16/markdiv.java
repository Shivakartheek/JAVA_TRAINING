import java.util.Scanner;

public class markdiv {
    static void divide(int a, int b) throws ArithmeticException{
        if(b==0){
            throw new ArithmeticException();
        }
        System.out.println(a/b);
    } 
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter 1st number: ");
        int a=sc.nextInt();
        System.out.print("Enter 2nd number: ");
        int b=sc.nextInt();
        try{ 
            divide(a, b);
        }
        catch(ArithmeticException e){
            System.out.println("Error: zero division Error");
        }
        System.out.println("program completed.");
        sc.close();
    }

}
